// 1. Calling parent class constructor using super()

class A11 {
    A11() {
        System.out.println("Parent class ConstructorA");
    }

    A11(int i) {
        System.out.println("ParentA: i=" + i);
    }
}

class B11 extends A11 {

    B11() {
        super(); // Calls parent class default constructor
        // super() must always be the first statement in child constructor

        System.out.println("Child class ConstructorB");
    }

    B11(int i) {
        super(999); // Calls parent class parameterized constructor

        System.out.println("B child class: param constn i:" + i);
    }
}

public class SuperConstructor {
    public static void main(String[] args) {

        new B11(); // Calls default constructor
        new B11(9); // Calls parameterized constructor
    }
}