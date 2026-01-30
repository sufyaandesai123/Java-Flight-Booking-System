// ==============================
// Manager.java
// ==============================
package lab1;

import java.util.Scanner;

public class Manager {

    // Use ONE Scanner for the whole program
    private static final Scanner sc = new Scanner(System.in);

    private Flight[] flights;
    private Ticket[] tickets;
    private int flightCount = 0;
    private int ticketCount = 0;

    public Manager(int maxFlights, int maxTickets) {
        flights = new Flight[maxFlights];
        tickets = new Ticket[maxTickets];
    }

    // ---------- Safe input helpers ----------
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }
    // ---------------------------------------

    public void createFlights() {
        int n = readInt("How many flights do you want to create? ");

        for (int i = 0; i < n; i++) {
            System.out.println("\nCreating flight " + (i + 1));

            int num = readInt("Flight number: ");
            String origin = readLine("Origin: ");
            String destination = readLine("Destination: ");
            String time = readLine("Departure time: ");
            int cap = readInt("Capacity: ");
            double price = readDouble("Original price: ");

            flights[flightCount++] = new Flight(num, origin, destination, time, cap, price);
        }
    }

    public void displayAvailableFlights(String origin, String destination) {
        System.out.println("\nAvailable flights from " + origin + " to " + destination + ":");
        boolean found = false;

        for (int i = 0; i < flightCount; i++) {
            Flight f = flights[i];
            if (f.getOrigin().equals(origin)
                    && f.getDestination().equals(destination)
                    && f.getNumberOfSeatsLeft() > 0) {

                System.out.println(f);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available flights found.");
        }
    }

    public Flight getFlight(int flightNumber) {
        for (int i = 0; i < flightCount; i++) {
            if (flights[i].getFlightNumber() == flightNumber) {
                return flights[i];
            }
        }
        return null;
    }

    public Ticket bookSeat(int flightNumber, Passenger p) {
        Flight f = getFlight(flightNumber);

        if (f == null) {
            System.out.println("No such flight.");
            return null;
        }

        if (!f.bookASeat()) {
            System.out.println("No seats left on that flight.");
            return null;
        }

        double finalPrice = p.applyDiscount(f.getOriginalPrice());
        Ticket t = new Ticket(p, f, finalPrice);

        tickets[ticketCount++] = t;

        System.out.println("Booked successfully: " + t);
        return t;
    }

    public static void main(String[] args) {
        Manager m = new Manager(50, 200);

        System.out.println("=== Flight Booking System Demo ===");
        m.createFlights();

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1) Display available flights");
            System.out.println("2) Book a seat");
            System.out.println("3) Exit");

            int choice = readInt("Choose: ");

            if (choice == 1) {
                String origin = readLine("Enter origin: ");
                String destination = readLine("Enter destination: ");
                m.displayAvailableFlights(origin, destination);

            } else if (choice == 2) {
                int flightNumber = readInt("Enter flight number: ");
                String name = readLine("Passenger name: ");
                int age = readInt("Passenger age: ");

                String type = readLine("Member (M) or NonMember (N)? ").trim().toUpperCase();

                Passenger p;
                if (type.equals("M")) {
                    int years = readInt("Years of membership: ");
                    p = new Member(name, age, years);
                } else {
                    p = new NonMember(name, age);
                }

                Ticket t = m.bookSeat(flightNumber, p);
                if (t != null) {
                    System.out.println("Ticket created:");
                    System.out.println(t);
                }

            } else if (choice == 3) {
                System.out.println("Goodbye!");
                break;

            } else {
                System.out.println("Invalid choice.");
            }
        }

        // Do not close sc in case NetBeans reuses stdin
    }
}
