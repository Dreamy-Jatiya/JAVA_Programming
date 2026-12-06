//1.Inheritance
//2. Method Overriding
//3.DMD


import java.util.Scanner;

// Parent class
class GameA{
    void play(){
        System.out.println("play Game");
    }
}

// Child class 1
class Cricket_A extends GameA{
    // Method Overriding
    @Override
    void play(){
        System.out.println("Sanju Samson is the best Cricket Player");
    }
}

// Child class 2
class Chess_A extends GameA{
    // Method Overriding
    @Override
    void play(){
        System.out.println("D Gukesh is the best Chess player");
    }
}

// Child class 3
class Tennis_A extends GameA{
    // Method Overriding
    @Override
    void play(){
        System.out.println("Sania Mirza is the best Tennis player");
    }
}

public class DMD_Game {
    public static void main(String[] args) {

        // Parent class reference
        GameA z = new GameA();

        // Creating child class objects
        Cricket_A c = new Cricket_A();
        Chess_A ch = new Chess_A();
        Tennis_A t = new Tennis_A();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter game (cr/ch/tn):");
        String choice = sc.next();

        // Dynamic Method Dispatch
        if(choice.equals("cr")){
            z = c;
        }
        else if(choice.equals("ch")){
            z = ch;
        }
        else if(choice.equals("tn")){
            z = t;
        }

        // Calls the overridden method at runtime
        z.play();

        sc.close();
    }
}
