package LogMethods;
import java.util.Scanner;

class Methods {

    // the Saved user data
    private static final String VALID_EMAIL = "mohamed@intrast.com";
    private static final String VALID_PASSWORD = "mohamed123";
    private static final int MAX_ATTEMPTS = 3;
    private static final Scanner input=new Scanner(System.in);

    public static void main(String[] args) {
        startLoginProcess();
    }

    //log in methods
    public static void startLoginProcess() {
        boolean loggedIn = false;
        int attempts = 0;

            while (attempts < MAX_ATTEMPTS && !loggedIn) {
                String email = askForEmail(input);
                String password = askForPassword(input);

                if (loggedIn) {
                    System.out.println("Invalid login. \" + remainingAttempts + \" attempts left.");
                    continue;
                }

                if (authenticate(email, password)) {
                    loggedIn = true;
                    printSuccessMessage();
                } else {
                    attempts++;
                    printFailureMessage(attempts);
                }
            }

            if (!loggedIn) {
                printLockoutMessage();
            }
        }

    // input email method
    public static String askForEmail(Scanner input) {
        System.out.print("Email: ");
        return input.nextLine().trim();
    }

    // input password method
    public static String askForPassword(Scanner input) {
        System.out.print("Password: ");
        return input.nextLine();
    }


    // Chack data method
    public static boolean authenticate(String email, String password) {
        return VALID_EMAIL.equalsIgnoreCase(email) && VALID_PASSWORD.equals(password);
    }

    // success message login method
    public static void printSuccessMessage() {
        System.out.println("Login successful!");
    }

    // invalid login message methods
    public static void printFailureMessage(int attempts) {
        int remaining = MAX_ATTEMPTS - attempts;
        System.out.printf("Invalid login. " + MAX_ATTEMPTS + " attempts left.");

    }

    // Account locked message methods
    public static void printLockoutMessage() {
        System.out.println("Too many attempts, account locked.");
    }

        }





