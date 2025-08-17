package inhertance;

public class Student extends Person {

    protected String studentId;
    protected char   grade;


    public Student (String name, int age,String studentId, char studentGrade)
    {

        super(name, age);

        this.studentId=studentId;
        this.grade=studentGrade;
    }


    // Setters
    public void setStudentId (String studentId)
    {
        this.studentId=studentId;
    }

    public void setStudentGrade (char studentGrade)
    {
        this.grade=studentGrade;
    }

    //overridden Action methods
    @Override
    public void displayInfo()
    {
        super.displayInfo();
        System.out.println("Student ID: "+this.studentId+", Grade "+this.grade);
    }
    @Override
    public void celebratingBirthday()
    {
        super.celebratingBirthday();
        System.out.println(this.name+", with ID: "+this.studentId+", have a grade "+this.grade);
    }
    // specific method
    public void study()
    {
        System.out.printf("The student: %s with the ID: %s is now studying\n",this.name,this.studentId);
    }

}