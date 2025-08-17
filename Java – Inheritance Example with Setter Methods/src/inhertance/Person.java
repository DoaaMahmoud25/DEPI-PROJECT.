package inhertance;

public class Person {

    protected String name;
    protected int age;


    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }


    //Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }

    public String getName() {
        return this.name;
    }

    //Action methods
    public void displayInfo() {
        System.out.println("Hello, I'm " + this.name + ", my age is " + this.age);
    }

    public void celebratingBirthday() {
        System.out.println(this.name + " is now, " + this.age + " years old!, Happy birthdaaay! <3.");
    }


    public void celebrateBirthday() {
    }
}