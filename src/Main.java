
public class Main {

    public static void main(String[] args) {

        Student[] students = {
            new Student("Aruzhan", 101, "Software Engineering"),
            new Student("Dana", 102, "Software Engineering"),
            new Student("Emil", 103, "Software Engineering"),
            new Student("Yasmina", 104, "Software Engineering"),
            new Student("Alina", 105, "Software Engineering")
        };

        students[0].updateGPA(3.8);
        students[0].addCredits(30);

        students[1].updateGPA(3.2);
        students[1].addCredits(25);

        students[2].updateGPA(3.6);
        students[2].addCredits(28);

        students[3].updateGPA(3.9);
        students[3].addCredits(35);

        students[4].updateGPA(2.9);
        students[4].addCredits(20);

        Course course = new Course(
            "Object-Oriented Programming",
            "Askar Khaimuldin",
            students.length
        );

        System.out.println("=== STUDENTS ===");

        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
            System.out.println(students[i]);
        }

        System.out.println("\n=== COURSE INFORMATION ===");
        System.out.println(course);

        System.out.println("\n=== STATISTICS ===");

        System.out.printf("Average GPA: %.2f%n",
                course.courseAverageGPA());

        System.out.println("Highest credit student: "
                + course.highestCreditStudent().getName());

        System.out.println("Top GPA student: "
                + getTopStudent(students).getName());

        System.out.println("Honors students: "
                + countHonors(students));

        System.out.println("Total credits: "
                + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = null;

        for (Student s : arr) {
            if (s != null) {
                if (top == null || s.getGpa() > top.getGpa()) {
                    top = s;
                }
            }
        }

        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;

        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }

        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;

        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }

        return total;
    }
}