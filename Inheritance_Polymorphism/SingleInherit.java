// Write a Java program to demonstrate Hierarchical Inheritance
// by creating one parent class A and two child classes B and C.

class A { // Parent class
    int i = 10;
    int j = 20;

    void addA() {
        System.out.println("Parent i+j = " + (i + j));
    }
}

class B extends A { // Child class of A
    int k = 70;

    void addB() {
        System.out.println(i + j + k); // Accessing parent class variables
    }
}

class C extends A { // Another child class of A (sibling of B)
    int l = 80;

    void addC() {
        System.out.println("Sibling class: " + (i + j + l));
    }
}

public class SingleInherit {
    public static void main(String[] args) {

        B b = new B(); // Creating child class B object

        b.i = 21;
        b.j = 70;

        b.addA(); // Calling parent class method using child object
        b.addB(); // Calling child class method

        A a = new A(); // Creating parent class object
        a.addA();

        C c = new C(); // Creating child class C object

        c.i = 1000;
        c.j = 2000;

        c.addC(); // Calling child class method
    }
}