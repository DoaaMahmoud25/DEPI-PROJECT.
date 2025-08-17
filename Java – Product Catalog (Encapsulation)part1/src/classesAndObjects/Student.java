package classesAndObjects;

public class Student {
    // Attributes
    private final String Name;
    private final int Age;
    private final String Major;
    private double gpa;

    // constructor( Setters )
    public Student(String name, int age, String major, double gpa) {
        this.Name = name;
        this.Age = age;
        this.Major = major;
        this.gpa = gpa;
    }

    // Method to update GPA (with validation)
    public void updateGpa(double newGpa) {
        System.out.println("Your current GPA is: " + gpa);
        if (newGpa < 0.0 || newGpa > 4.0) {
            System.out.println("Invalid new GPA: " + newGpa + " → GPA not updated.");
        } else {
            this.gpa = newGpa;
            System.out.println("Your new GPA is: " + newGpa);
        }
        System.out.println();
    }


        // Getters
        public String getName () {
            return Name;
        }

        public int getAge () {
            return Age;
        }

        public String getMajor () {
            return Major;
        }

        public double getGpa () {
            return gpa;
        }

        // method to display student details
        public void displayStudentDetails () {

            System.out.println("Name  : " + Name);
            System.out.println("Age : " + Age);
            System.out.println("Major : " + Major);
            System.out.println("Gpa : " + gpa);
            System.out.println("===================");
        }
    }

