public class Course {
    
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Invalid array size");
            
        }
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        if (s == null) {
            throw new IllegalArgumentException("Invalid student");
        }

        students[index] = s;
    }
    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;

        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }

        return count == 0 ? 0.0 : sum / count;
    }

    public Student highestCreditStudent() {
        Student highest = null;

        for (Student s : students) {
            if (s != null) {
                if (highest == null ||
                    s.getCredits() > highest.getCredits()) {
                    highest = s;
                }
            }
        }

        return highest;
    }

    @Override
    public String toString() {
        return "Course: " + courseName +
               ", Instructor: " + instructor +
               ", Average GPA: " + courseAverageGPA();
    }
}
