// super keyword:
// 1) For calling super class constructor
// 2) For accessing super class attribute
// 3) For calling super class method

class Shape {
    Shape() {
        System.out.println("Shape()");
    }

    Shape(String name) {
        System.out.println("Shape(name):" + name);
    }
}

class Square extends Shape {
    Square() {
        super("calling from Square"); // Calls parameterized constructor of Shape class
        System.out.println("This is Square");
    }
}

public class SuperDemoA1 {
    public static void main(String[] args) {
        new Square(); // Creates Square object and calls its constructor
    }
}