import java.util.Scanner; //it imports the Scanner class from java utility package.

public class Multiplication { // It defines the class named Multiplication.
    public static void main(String[] args) { // Java checks to see if this exists before it runs your code. I.e. (It is
                                             // a gateway java uses to enter and run your code.).
        Scanner input = new Scanner(System.in); // It is used to accept users input
        System.out.println("Enter your Number for multiplication:"); // It is statement used to print your program (i.e.
                                                                     // gives output).
        int num = input.nextInt(); // It reads the number you input.
        System.out.println("Please enter your name:");
        String name = input.next(); // It reads the string value you input.
        System.out.println(name + "-" + "Your Multiplication table is being generated please be patient;");
        System.out.println("---------------");

        for (int num2 = 1; num2 <= 22; num2++) { // It is the main part of the program that tells java to multiply the
                                                 // number you input from 1 to 25.
            System.out.println(num + "*" + num2 + "=" + (num * num2));
        }
        input.close(); // closes the scanner.
        System.out.println(name + "-" + "Would you like to generate a new multiplication table?");
    }

}