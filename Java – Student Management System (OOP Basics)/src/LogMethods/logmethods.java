package LogMethods;

import java.util.Scanner;

public class logmethods {

    public static void main(String[] args) {
        // inputs from user
        final String validEMail = "mohamed@intrast.com";
        final String validPassword = "mohamed123";


        int loginAttempts = 0;            // Counter for login attempts
        boolean loggedIn = false;        // Flag to track successful login
        final int MAX_ATTEMPTS = 3;     // Maximum allowed login attempts
        Scanner input = new Scanner(System.in);

        // method login
        int remainingAttempts = MAX_ATTEMPTS;
        while (loginAttempts < MAX_ATTEMPTS) {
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


        // method collects userdata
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

            // method for Grade Evaluation
            while (grade < 0 || grade > 100) {
                System.out.println("Invalid grade");
                System.out.println("Please enter your grade  0-100");
                grade = input.nextInt();
                input.nextLine();
            }

            // method calculateLetterGrade
            Void Char;
            int score = 0;
            {
                char Grade;

                if (score < 60) {
                    grade = 'F'; // F
                } else if (score >= 60 && score < 70) {
                    grade = 'D'; // D
                } else if (score >= 70 && score < 80) {
                    grade = 'C'; // C
                } else if (score >= 80 && score < 90) {
                    grade = 'B'; // B
                } else if (score >= 90 && score <= 100) {
                    grade = 'A'; // A
                } else {
                    grade = '0'; // invalid grade
                }

                return;
            }

        }


    }
}


