import Service.*;
import Model.*;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Platform tab = new Platform();
    

        Scanner sc = new Scanner(System.in);

        int choice = 0;
        while(true)
        {
            

            System.out.println("1-Login");
            System.out.println("2-Signup");
            System.out.println("3-Exit");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1: tab.logInPage(sc); break;
                case 2: tab.signUpPage(sc); break;
                case 3: System.exit(0); break;
                default:
                    System.out.println("Invalid Option");
            }
            

        }
    }
}