package ie.atu;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        //Prompt user for a second number
        //Display the total on the screen
        Scanner scan1 = new Scanner(System.in);
        //Please first number
        System.out.println("Please enter a number: ");
        double firstNum = scan1.nextDouble();
        System.out.println("You entered " + firstNum);

        //Please enter second number
        System.out.println("Please enter a second number: ");
        double secondnum = scan1.nextDouble();
        System.out.println("You entered " + secondnum);

        double sum = firstNum + secondnum;
        System.out.println("The sum is: " + sum);
    }
}
