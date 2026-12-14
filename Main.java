
import java.util.Date;

class Person {
    String name;
    String address;
    String phone;
    String email;

    Person(String name, String address, String phone, String email) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }
}

class Student extends Person {
    String status;

    Student(String name, String address, String phone, String email, String status) {
        super(name, address, phone, email);
        this.status = status;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Status: " + status);
    }
}

class Employee extends Person {
    String office;
    double salary;
    Date dateHired;

    Employee(String name, String address, String phone, String email,
             String office, double salary) {
        super(name, address, phone, email);
        this.office = office;
        this.salary = salary;
        this.dateHired = new Date();
    }

    @Override
    void display() {
        super.display();
        System.out.println("Office: " + office);
        System.out.println("Salary: " + salary);
        System.out.println("Date Hired: " + dateHired);
    }
}

class Faculty extends Employee {
    String officeHours;
    String rank;

    Faculty(String name, String address, String phone, String email,
            String office, double salary, String officeHours, String rank) {
        super(name, address, phone, email, office, salary);
        this.officeHours = officeHours;
        this.rank = rank;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Office Hours: " + officeHours);
        System.out.println("Rank: " + rank);
    }
}

class Staff extends Employee {
    String title;

    Staff(String name, String address, String phone, String email,
          String office, double salary, String title) {
        super(name, address, phone, email, office, salary);
        this.title = title;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Title: " + title);
    }
}

public class Main {
    public static void main(String[] args) {

        Student s = new Student(
                "Muzamil", "Lahore", "03001234567", "muzz@gmail.com", "Freshman"
        );

        Faculty f = new Faculty(
                "Ahmed", "Islamabad", "03111234567", "ahmed@gmail.com",
                "Room 101", 80000, "9 AM - 2 PM", "Professor"
        );

        Staff st = new Staff(
                "Usman", "Karachi", "03221234567", "usman@gmail.com",
                "Room 202", 50000, "Manager"
        );

        System.out.println("----- STUDENT -----");
        s.display();

        System.out.println("\n----- FACULTY -----");
        f.display();

        System.out.println("\n----- STAFF -----");
        st.display();
    }
}
