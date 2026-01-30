// ==============================
// NonMember.java
// ==============================
package lab1;

public class NonMember extends Passenger {

    public NonMember(String name, int age) {
        super(name, age);
    }

    @Override
    public double applyDiscount(double p) {
        // No discount for non-members
        return p;
    }
}
