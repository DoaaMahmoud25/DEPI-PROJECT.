package classesAndObjects;


public class Demo {

    public static void main(String[] args) {

            // Creating a new student object
            Student st1 = new Student("Doaa", 25 , "Softwaretesting ",3.2);
            Student st2 = new Student("Nada", 27 , "Doctor",1.5);
            Student st3 = new Student("Ali",  29 , "Engineering",2.4);

         // Displaying their details

        st1.displayStudentDetails();
        st2.displayStudentDetails();
        st3.displayStudentDetails();



        }
    }



