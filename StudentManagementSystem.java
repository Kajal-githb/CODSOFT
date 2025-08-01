import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int roll;
    String name;
    String grade;
    String course;
    String address;

    public Student(int roll, String name, String grade, String course, String address) {
        this.roll = roll;
        this.name = name;
        this.grade = grade;
        this.course = course;
        this.address = address;
    }

    public void display() {
        System.out.println("Roll No: " + roll);
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
        System.out.println("Course: " + course);
        System.out.println("Address: " + address);
        System.out.println("----------------------------------");
    }
}

class StudentManagement {
    ArrayList<Student> stdList = new ArrayList<>();

    public void addStudent(Student student) {
        stdList.add(student);
        System.out.println("Student added successfully.");
    }

    public void removeStudent(int roll) {
        boolean found = false;
        for (Student s : stdList) {
            if (s.roll == roll) {
                stdList.remove(s);
                System.out.println("Student removed successfully.");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student not found.");
        }
    }

    public void searchStudent(int roll) {
        boolean found = false;
        for (Student s : stdList) {
            if (s.roll == roll) {
                System.out.println("Student found:");
                s.display();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student not in the list.");
        }
    }

    public void displayAllStudents() {
        if (stdList.isEmpty()) {
            System.out.println("No students to display.");
        } else {
            for (Student s : stdList) {
                s.display();
            }
        }
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagement sm = new StudentManagement();

        while (true) {
            System.out.println("\n====== Student Management System ======");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();  // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    Student s = new Student(roll, name, grade, course, address);
                    sm.addStudent(s);
                    break;

                case 2:
                    System.out.print("Enter Roll Number to remove: ");
                    int r = sc.nextInt();
                    sm.removeStudent(r);
                    break;

                case 3:
                    System.out.print("Enter Roll Number to search: ");
                    int searchRoll = sc.nextInt();
                    sm.searchStudent(searchRoll);
                    break;

                case 4:
                    sm.displayAllStudents();
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
