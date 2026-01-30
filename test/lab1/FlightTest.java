package lab1;

import org.junit.Test;
import static org.junit.Assert.*;

public class FlightTest {

    @Test
    public void testConstructorValid() {
        Flight f = new Flight(100, "Toronto", "Vancouver", "10:00", 2, 500.0);

        assertEquals(100, f.getFlightNumber());
        assertEquals("Toronto", f.getOrigin());
        assertEquals("Vancouver", f.getDestination());
        assertEquals("10:00", f.getDepartureTime());
        assertEquals(2, f.getCapacity());
        assertEquals(2, f.getNumberOfSeatsLeft());
        assertEquals(500.0, f.getOriginalPrice(), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidConstructorSameOriginDestination() {
        new Flight(101, "Toronto", "Toronto", "11:00", 10, 200.0);
    }

    @Test
    public void testGettersSetters() {
        Flight f = new Flight(200, "A", "B", "12:00", 5, 100.0);

        f.setFlightNumber(201);
        f.setOrigin("C");
        f.setDestination("D");
        f.setDepartureTime("13:00");
        f.setCapacity(8);
        f.setNumberOfSeatsLeft(7);
        f.setOriginalPrice(150.0);

        assertEquals(201, f.getFlightNumber());
        assertEquals("C", f.getOrigin());
        assertEquals("D", f.getDestination());
        assertEquals("13:00", f.getDepartureTime());
        assertEquals(8, f.getCapacity());
        assertEquals(7, f.getNumberOfSeatsLeft());
        assertEquals(150.0, f.getOriginalPrice(), 0.0001);
    }

    @Test
    public void testBookASeatSuccessAndFail() {
        Flight f = new Flight(300, "X", "Y", "14:00", 2, 100.0);

        assertTrue(f.bookASeat());
        assertEquals(1, f.getNumberOfSeatsLeft());

        assertTrue(f.bookASeat());
        assertEquals(0, f.getNumberOfSeatsLeft());

        assertFalse(f.bookASeat());
        assertEquals(0, f.getNumberOfSeatsLeft());
    }

    @Test
    public void testToStringContainsInfo() {
        Flight f = new Flight(400, "M", "N", "15:00", 3, 250.0);
        String s = f.toString();

        assertTrue(s.contains("400"));
        assertTrue(s.contains("M"));
        assertTrue(s.contains("N"));
        assertTrue(s.contains("15:00"));
        assertTrue(s.contains("250.0"));
    }
}
