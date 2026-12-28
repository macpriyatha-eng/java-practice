import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");
            System.out.println("4. Search Student");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter student marks: ");
                    double marks = sc.nextDouble();

                    Student student = new Student(id, name, marks);
                    students.add(student);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        System.out.println("Student Details:");
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                    break;
  case 4:
    System.out.print("Enter Student ID: ");
    int searchId = sc.nextInt();

    boolean found = false;

    for(Student s : students) {
        if(s.getId() == searchId) {
            System.out.println("Student Found!");
            System.out.println(s);
            found = true;
            break;
        }
    }

    if(!found) {
        System.out.println("Student Not Found!");
    }
    break;
      case 3:
                    System.out.println("Program exited.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}
