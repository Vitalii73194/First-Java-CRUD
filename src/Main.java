
import java.util.Scanner;

public class Main {
    public static void pressEnter(Scanner scanner) {
        System.out.println("\nPress ENTER to continue...");
        scanner.nextLine();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Add student");
            System.out.println("2. View students");
            System.out.println("3. Search student");
            System.out.println("4. Update student");
            System.out.println("5. Delete student");
            System.out.println("0. Exit\n");

            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            System.out.println("");

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    String id = scanner.nextLine();

                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    manager.addStudent(id, name, age);
                    pressEnter(scanner);
                    break;

                case 2:
                    manager.viewStudents();
                    pressEnter(scanner);
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    id = scanner.nextLine();

                    Student student = manager.findStudent(id);

                    if (student != null) {
                        System.out.println(student);
                    } else {
                        System.out.println("Student not found.");
                    }
                    pressEnter(scanner);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    id = scanner.nextLine();

                    System.out.print("Enter new name: ");
                    name = scanner.nextLine();

                    System.out.print("Enter new age: ");
                    age = scanner.nextInt();
                    scanner.nextLine();

                    manager.updateStudent(id, name, age);
                    pressEnter(scanner);
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    id = scanner.nextLine();

                    manager.deleteStudent(id);
                    pressEnter(scanner);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option!");
                    pressEnter(scanner);
            }
        }
    }
}
