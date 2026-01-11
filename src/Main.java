import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();
        service.setStudents(FileUtil.loadData());

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- STUDENT MANAGEMENT SYSTEM ---");
            System.out.println("\t 1. Add Student");
            System.out.println("\t 2. View Students");
            System.out.println("\t 3. Update Student");
            System.out.println("\t 4. Delete Student");
            System.out.println("\t 5. Save & Exit");
            System.out.print("\nEnter choice: ");

            choice = readInt(sc);

            switch (choice) {

                case 1:
                    addStudent(sc, service);
                    break;

                case 2:
                    service.viewStudents();
                    break;

                case 3:
                    updateStudent(sc, service);
                    break;

                case 4:
                    deleteStudent(sc, service);
                    break;

                case 5:
                    FileUtil.saveData(service.getStudents());
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1–5.");
            }

        } while (choice != 5);

        sc.close();
    }

    private static void addStudent(Scanner sc, StudentService service) {

        int id;
        while (true) {
            System.out.print("Enter Student ID: ");
            id = readInt(sc);

            if (service.isIdExists(id)) {
                System.out.println("Student ID already exists. Try again.");
            } else {
                break;
            }
        }

        String name = readString(sc, "Student Name: ");
        int age = readIntWithMessage(sc, "Student Age: ");
        String education = readString(sc, "Education: ");
        String course = readString(sc, "Course: ");

        service.addStudent(new Student(id, name, age, education, course));
        System.out.println("Student added successfully.");
    }

    private static void updateStudent(Scanner sc, StudentService service) {

        System.out.print("Enter ID to update: ");
        int id = readInt(sc);

        if (!service.isIdExists(id)) {
            System.out.println("Student not found.");
            return;
        }

        String name = readString(sc, "Enter New Name: ");
        int age = readIntWithMessage(sc, "Enter New Age: ");
        String education = readString(sc, "Enter New Education: ");
        String course = readString(sc, "Enter New Course: ");

        service.updateStudent(id, name, age, education, course);
    }

    private static void deleteStudent(Scanner sc, StudentService service) {

        System.out.print("Enter ID to delete: ");
        int id = readInt(sc);

        service.deleteStudent(id);
    }

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input! Numbers only.");
            sc.next();
            System.out.print("Try again: ");
        }
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    private static int readIntWithMessage(Scanner sc, String message) {
        System.out.print(message);
        return readInt(sc);
    }

    private static String readString(Scanner sc, String message) {
        String input;
        while (true) {
            System.out.print(message);
            input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}
