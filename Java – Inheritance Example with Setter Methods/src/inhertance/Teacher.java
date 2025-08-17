package inhertance;

public class Teacher extends Person {


    protected  String teacherId;
    protected  String subject;


    public Teacher (String name, int age,String teacherId, String subject) {

        super(name, age);

        this.teacherId=teacherId;
        this.subject=subject;
    }


    //Setters
    public void setTeacherId (String teacherId)
    {
        this.teacherId=teacherId;
    }

    public void setTeachingSubject (String subject)
    {
        this.subject = subject;
    }

    // overridden Action methods
    @Override
    public void displayInfo()
    {
        super.displayInfo();
        System.out.println("Teacher ID: "+this.teacherId+", and teaches "+this.subject);
    }
    @Override
    public void celebratingBirthday()
    {
        super.celebratingBirthday();
        System.out.println("We are celebrating Teacher: "+this.name+ " who has ID: "+this.teacherId+", and teaches "+this.subject);
    }
    // specific class method
    public void teach()
    {
        System.out.println(this.name+" with the ID: "+this.teacherId+" is now Teaching ("+this.subject+").");
    }

}