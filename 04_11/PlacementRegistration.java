import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    String usn;
    String name;
    String branch;
    double cgpa;

    // Constructor
    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    // Display student details
    void displayStudent() {
        System.out.println("USN    : " + usn);
        System.out.println("Name   : " + name);
        System.out.println("Branch : " + branch);
        System.out.println("CGPA   : " + cgpa);
        System.out.println("--------------------------------");
    }
}

public class PlacementRegistration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> studentList = new ArrayList<>();
        HashMap<String, Student> studentMap = new HashMap<>();
        int choice = 0;

        do {
            System.out.println("\n===== COLLEGE PLACEMENT REGISTRATION =====");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student Record");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine(); // Clear newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine(); // Clear invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine().trim().toUpperCase();

                    if (studentMap.containsKey(usn)) {
                        System.out.println("Student with this USN is already registered!");
                        break;
                    }

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine().trim();

                    double cgpa;
                    System.out.print("Enter CGPA: ");
                    try {
                        cgpa = sc.nextDouble();
                        sc.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid CGPA! Please enter a valid number.");
                        sc.nextLine();
                        break;
                    }

                    if (cgpa < 0 || cgpa > 10) {
                        System.out.println("Invalid CGPA! Enter a value between 0 and 10.");
                        break;
                    }

                    Student s = new Student(usn, name, branch, cgpa);
                    studentList.add(s);
                    studentMap.put(usn, s);
                    System.out.println("Student registered successfully!");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    String searchUSN = sc.nextLine().trim().toUpperCase();

                    if (studentMap.containsKey(searchUSN)) {
                        System.out.println("\nStudent Record Found:");
                        Student found = studentMap.get(searchUSN);
                        found.displayStudent();
                    } else {
                        System.out.println("Student record not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    String removeUSN = sc.nextLine().trim().toUpperCase();

                    if (studentMap.containsKey(removeUSN)) {
                        Student removed = studentMap.remove(removeUSN);
                        studentList.remove(removed);
                        System.out.println("Student record removed successfully!");
                    } else {
                        System.out.println("Student record not found!");
                    }
                    break;

                case 4:
                    if (studentList.isEmpty()) {
                        System.out.println("No students registered!");
                    } else {
                        System.out.println("\n===== REGISTERED STUDENTS =====");
                        Iterator<Student> itr = studentList.iterator();
                        while (itr.hasNext()) {
                            Student student = itr.next();
                            student.displayStudent();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Placement Registration System.");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
