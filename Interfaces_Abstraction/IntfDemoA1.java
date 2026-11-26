// Interface 1
interface IntfA1 {
    int var = 99; // Implicitly public, static and final

    void meth1(); // Implicitly public and abstract

    void meth2(int i);
}

// Interface 2
interface IntfA2 {
    void meth3(); // Abstract method
}

// Implementing multiple interfaces
class MyClassA implements IntfA1, IntfA2 {

    // Implementing methods of IntfA1
    public void meth1() {
        System.out.println("meth1");
    }

    public void meth2(int i) {
        System.out.println("meth2 " + i);
    }

    // Implementing method of IntfA2
    @Override
    public void meth3() {
        System.out.println("meth3");
    }
}

public class IntfDemoA1 {
    public static void main(String[] args) {

        // Interface reference holding child class object
        // DMD (Dynamic Method Dispatch)
        IntfA1 c1 = new MyClassA();
        c1.meth1();
        c1.meth2(50);

        // Creating object of MyClassA
        MyClassA c2 = new MyClassA();

        c2.meth1();
        c2.meth2(88);
        c2.meth3();
    }
}