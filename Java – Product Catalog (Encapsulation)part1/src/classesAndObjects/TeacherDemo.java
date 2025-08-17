package classesAndObjects;

public class TeacherDemo {

    public static void main(String[] args) {

        // Creating a new student object
        Teacher te1 = new Teacher("Doaa", 27 , "MATH "   ,  5);
        Teacher te2 = new Teacher("Maha", 29 , "Art "    ,  7);
        Teacher te3 = new Teacher("ola",  35 , "English ",  11);

        // Displaying their details

        te1.displayTeacherDetails();
        te2.displayTeacherDetails();
        te3.displayTeacherDetails();



    }

}
