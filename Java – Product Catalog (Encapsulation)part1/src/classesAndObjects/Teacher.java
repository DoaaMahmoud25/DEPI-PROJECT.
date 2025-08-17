package classesAndObjects;

import javax.security.auth.Subject;

public class Teacher {

    // Attributes
   String Name;
   int Age;
   String Subject;
   int experiencyears;


    // constructor to initialize the teacher object
    public  Teacher(String name, int age, String subject, int experiencyears) {
        this.Name = name;
        this.Age = age;
        this.Subject= subject;
        this.experiencyears = experiencyears;
    }

    // Getters
    public String getName() {
        return Name;
    }

    public int getAge() {
        return Age;
    }

    public String getSubject() {
        return Subject;
    }
    public int Experiencyears () {
        return experiencyears;
    }

    // method to display student details
    public void displayTeacherDetails () {

        System.out.println("Name  : " + Name);
        System.out.println("Age : " + Age);
        System.out.println("Subject : " + Subject);
        System.out.println("experiencyears : " + experiencyears);
        System.out.println("===================");


    }

}


