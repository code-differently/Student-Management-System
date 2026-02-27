package students.michaelmoss;


public class students extends person {


        private int gradeLevel;
        private double gpa;

        public int getGradeLevel() {
            return gradeLevel;
        }

        public void setGradeLevel(int gradeLevel) {
            this.gradeLevel = gradeLevel;
        }

        public double getGpa() {
            return gpa;
        }

        public void setGpa(double gpa) {
            this.gpa = gpa;
        }

        public boolean isOnHonorRoll() {
            return gpa >= 3.5;
        }

        @Override
        public String getSummary() {
            String honor = isOnHonorRoll() ? "Yes" : "No";

            return "[Student] " + getFullName()
                    + " | Grade Level: " + gradeLevel
                    + " | GPA: " + gpa
                    + " | Honor Roll: " + honor;
        }
    }

