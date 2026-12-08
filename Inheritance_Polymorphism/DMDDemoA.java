// DMD: To implement run-time polymorphism

class A_DMD {
    void getter() {
        System.out.println("A_DMD");
    }
}

class B_DMD extends A_DMD {
    @Override
    void getter() { // Overridden method
        System.out.println("B_DMD");
    }
}

class C_DMD extends A_DMD {
    @Override
    void getter() { // Overridden method
        System.out.println("C_DMD");
    }
}

public class DMDDemoA {
    public static void main(String[] args) {

        A_DMD a = new A_DMD(); // Parent class object
        B_DMD b = new B_DMD();
        C_DMD c = new C_DMD();

        a.getter(); // Calls parent class getter()

        A_DMD z; // Parent class reference (magic handle)

        z = b;       // Parent reference points to B object
        z.getter();  // DMD: Calls B_DMD's getter()

        z = c;       // Parent reference points to C object
        z.getter();  // DMD: Calls C_DMD's getter()
    }
}