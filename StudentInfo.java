interface StudentInfo {
    void displayInfo();
}

interface Result {
    void calculateResult();
}

class Student implements StudentInfo, Result {

    private String name;
    private int rollNo;
    private int marks;

    // Constructor
    Student(String name, int rollNo, int marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public int getMarks() {
        return marks;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }

    public void calculateResult() {
        System.out.println("Marks: " + marks);

        if (marks >= 50) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }
    }
}

class Main {
    public static void main(String[] args) {

        Student s = new Student("Muzamil", 101, 85);

        s.displayInfo();
        s.calculateResult();

        s.setMarks(45);

        System.out.println("Updated Marks: " + s.getMarks());
    }
}