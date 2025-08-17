package classesAndObjects;

public class UniversityApp {

        public static void main(String[] args) {

            // St1 : Doaa
            System.out.println("Creating first student (Doaa)...");
            Student student1 = new Student("Doaa", 21, "Software Testing", 3.2);

            // St2: Nada
            System.out.println("Creating second student (Nada)...");
            Student student2 = new Student("Nada", 22, "Cybersecurity", 3.6);

            System.out.println("===============================");
            System.out.println("Displaying student information before GPA update");
            System.out.println("===============================");

            // show first student
            System.out.println("Student 1 Info:");
            student1.displayStudentDetails();

            // show second student
            System.out.println("Student 2 Info:");
            student2.displayStudentDetails();

            System.out.println("===============================");
            System.out.println("Updating GPA for Student 1 (Doaa)");
            System.out.println("===============================");

            // update gpa for the first student
            student1.updateGpa(3.9);

            System.out.println("===============================");
            System.out.println("Displaying updated info for Student 1 only");
            System.out.println("===============================");

            // display st1 after update
            student1.displayStudentDetails();
        }
    }



