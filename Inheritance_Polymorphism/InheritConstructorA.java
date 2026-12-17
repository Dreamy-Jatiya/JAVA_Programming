// Constructor with Inheritance

class VehicleA{
    VehicleA(){//no-argument constructor
        System.out.println("Vehicle()");
    }

    VehicleA(int num){//parameterized constructor
        System.out.println("Vehicle(num)");
    }
}

class TruckA extends VehicleA{//child class
    TruckA(){
        //Implicitly calls parent class no-argument constructor using super()
        System.out.println("goods vehicle()");
    }
}

public class InheritConstructorA {
    public static void main(String[] args) {

        new TruckA();//create child class object
        new VehicleA(1111);//create parent class object


        //----------------OR------------------
/*
        //Creating child class object
        //First parent class constructor is called, then child class constructor
        TruckA tr=new TruckA();

        //Creating parent class object
        //Calls parameterized constructor of VehicleA
        VehicleA v=new VehicleA(1111);

*/
    }
}