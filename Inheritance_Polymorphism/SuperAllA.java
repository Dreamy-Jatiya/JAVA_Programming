// Super Keyword: Constructor, Variable and Method

class BankAccA1{
    double intr_rate=6.5;

    BankAccA1(double intr_rate){
        System.out.println("Parent: intr="+intr_rate);
    }

    void disp1(){
        System.out.println("Parent: disp()");
    }
}

class SavingAccA1 extends BankAccA1{
    double intr_rate=8.5;

    SavingAccA1(double intr_rate){
        super(intr_rate); // 1. super for calling parent constructor
        System.out.println("Child class construct:"+intr_rate);
    }

    void disp1(){
        System.out.println("child(): disp()");
        System.out.println("Child intr_rate:"+intr_rate);

        // 2. super for accessing parent class variable
        System.out.println("Parent Intr rate:"+super.intr_rate);

        // 3. super for calling parent class method
        super.disp1();
    }
}

public class SuperAllA {
    public static void main(String[] args) {
        SavingAccA1 s=new SavingAccA1(7.8);
        s.disp1();
    }
}