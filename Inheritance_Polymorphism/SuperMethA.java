// super keyword for calling parent class method

class A13{
    void disp(){
        System.out.println("Parent A: disp()");
    }
}

class B13 extends A13{
    void getter(){
        super.disp(); // Calls immediate parent class method
        System.out.println("Child B: getter()");
    }
}

public class SuperMethA {
    public static void main(String[] args) {
        B13 b = new B13();
        b.getter(); // Calls child class method
    }
}