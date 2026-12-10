// Super keyword for accessing parent class attributes (variables)

class GP{
    int i=80; // Grandparent class variable
}

class A12 extends GP{
    int i=10; // Parent class variable

    int temp=super.i; // Access GP class variable using super

    // A12(){
    //     temp=super.i;
    // }
}

class B12 extends A12{
    int i=99; // Child class variable

    void getter(){
        System.out.println("i="+i); 
        // Access current class variable

        System.out.println("this.i="+this.i);
        // Access current class variable using this

        System.out.println("super.i="+super.i);
        // Access immediate parent (A12) variable using super

        System.out.println("GP i="+temp);
        // Access GP variable stored in temp
    }
}

public class SuperAttribute {
    public static void main(String[] args) {
        B12 b=new B12();
        b.getter();
    }
}