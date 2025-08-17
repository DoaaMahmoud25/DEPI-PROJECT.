package inhertance;

public class Graduate extends Student {

    protected String major;
    protected int graduationYear;

    // Setters
    public  Graduate(String name, int age, String studentId, char grade, int graduationYear ) {
        super(name, age, studentId, grade);
        this.graduationYear = graduationYear;
    }

    public Graduate(String name, int age, String studentId, char studentGrade) {
        super(name, age, studentId, studentGrade);
    }

    // overridden Action methods
    @Override
    public void study(){
        super.study();
        System.out.printf("%s graduated in %d",this.name,this.graduationYear);
    }

    // overridden Action methods
    public void declareGraduationYear(){
        System.out.printf("%s has graduated in %d.",this.name,this.graduationYear);
        System.out.printf("The person %s has graduated in %d, in age %d%n",this.name,this.graduationYear,this.age);
    }
}
