// Demonstrate Multilevel Inheritance
// GrandParent -> ParentA -> ChildA

class GrandParent {
    String gp1 = "gp1"; // GrandParent instance variable
    double balance = 7000000; // GrandParent balance

    static final String surname = "$$$"; // Static final variable
}

class ParentA extends GrandParent { // ParentA inherits GrandParent
    String pname = "p1"; // ParentA instance variable

    protected double balance = 500000; // Hides GrandParent's balance
}

class ChildA extends ParentA { // ChildA inherits ParentA
    String cname = "c1"; // ChildA instance variable

    void dispChildDetail() {
        // Access ChildA variable, inherited surname and ParentA balance
        System.out.println(cname + " " + surname + " balance:" + balance);
    }
}

public class InheritDemo1 {
    public static void main(String[] args) {
        ChildA ca1 = new ChildA(); // Create ChildA object

        ca1.dispChildDetail(); // Call ChildA method
    }
}