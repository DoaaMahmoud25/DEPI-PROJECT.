package loginsystem;

import java.util.Scanner;

public class loginSystem {


        public static void main (String[] args) {
            // inputs from user
            String validEMail = "mohamed@intrast.com";
            String validPassword = "mohamed123";


            int loginAttempts = 0;            // Counter for login attempts
            boolean loggedIn = false;        // Flag to track successful login
            final int MAX_ATTEMPTS = 3;     // Maximum allowed login attempts
            Scanner input = new Scanner(System.in);


            int remainingAttempts = MAX_ATTEMPTS;
            while (loginAttempts < MAX_ATTEMPTS ) {
                System.out.print("Enter your email: ");
                String email = input.nextLine();

                System.out.print("Enter your password: ");
                String password = input.nextLine();

                if (email.equals(validEMail) && password.equals(validPassword)) {
                    System.out.println("Login successful!");
                    loggedIn = true;
                    break;
                } else {
                    loginAttempts++;
                    remainingAttempts = MAX_ATTEMPTS - loginAttempts;
                }

                if (remainingAttempts > 0) {
                    System.out.println("Invalid login. " + remainingAttempts + " attempts left.");
                } else {
                    System.out.println("Too many attempts, account locked.");
                }
            }

            if (loggedIn) {

                System.out.println("Please enter your constant code");
                final String constantCode = input.nextLine();
                System.out.println("Please enter your Full name");
                String fullName = input.nextLine();
                System.out.println("Please enter your Age");
                int Age = input.nextInt();
                input.nextLine();
                System.out.println("Please enter your grade");
                int grade = input.nextInt();
                input.nextLine();

                while (grade < 0 || grade > 100) {
                    System.out.println("Invalid grade");
                    System.out.println("Please enter your grade  0-100");
                    grade = input.nextInt();
                    input.nextLine();
                }

                char letterGrade;
                if (grade >= 90) {
                    letterGrade = 'A';
                } else if (grade >= 80) {
                    letterGrade = 'B';
                } else if (grade >= 70) {
                    letterGrade = 'C';
                } else if (grade >= 60) {
                    letterGrade = 'D';
                } else {
                    letterGrade = 'F';
                }


                System.out.println("\n======================");
                System.out.println("      User Data");
                System.out.println("======================");
                System.out.println(" Constant code : " + constantCode);
                System.out.println(" Full name     : " + fullName);
                System.out.println(" Age           : " + Age);
                System.out.println(" Grade         : " + grade);
                System.out.println(" Letter Grade  : " + letterGrade);
                System.out.println("======================\n");
                System.out.println(" End of Process");

            }

        }
    }


