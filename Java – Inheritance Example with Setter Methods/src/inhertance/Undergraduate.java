package inhertance;

    public class Undergraduate extends Student {

        private String major;
        private int year;


        public Undergraduate(String name, int age, String studentId, char grade, String major, int year) {

            super(name, age, studentId, grade);

            this.major = major;
            this.year = year;
        }



        // Setters
        public void setUnderGradStudentMajor(String major) {
            this.major = major;
        }

        public void setUnderGradStudentYear(int year) {
            this.year = year;
        }

        // overridden Action methods
        @Override
        public void displayInfo() {
            super.displayInfo();
            System.out.println("Major: " + major);
            System.out.println("Year: " + year);

        }

        //specific method
        public void declaringMajor() {
            System.out.printf("%s who has ID: %s selected the major of : %s\n ", this.name, this.studentId, this.major);
        }


    }

