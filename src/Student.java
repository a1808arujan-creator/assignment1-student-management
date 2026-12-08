public class Student {
    
    private String name;
    private int id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, int id, String major, double gpa, int credits) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }


    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }

    public void setName(String name) {
        if(name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("invalid student ID");
        }
        this.id = id;
    }

    public void setMajor(String major) {
        if(major == null || major.isEmpty()) {
            throw new IllegalArgumentException("Major cannot be empty.");
        }
        this.major = major;
    }

    public void setGpa(double gpa) {
        if(!Double.isFinite(gpa) ||gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0 and 4");
        }
        this.gpa = gpa;
    }

    public void setCredits(int credits) {
        if(credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative.");
        }
        this.credits = credits;
    }
    public void addCredits(int c) {
        if(c < 0) {
            throw new IllegalArgumentException("Additional credits cannot be negative.");
        }
        setCredits(credits + c);
    }
    public void updateGPA(double newGPA) {
        setGPA(newGPA);
    }

    public boolean inHonors() {
        return gpa >= 3.5;
    }

    @Override 
    public String toString() {
        return "Student{name='" + name + "', id=" + id + ", major='" + major + "', gpa=" + gpa + ", credits=" + credits + "}";
    }
}