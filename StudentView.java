import java.util.List;
import java.util.Scanner;

public class StudentView {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentController controller = new StudentController();

        while (true) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: // Add Student
                    System.out.print("Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Marks: ");
                    double marks = sc.nextDouble();
                    sc.nextLine();
                    Student s = new Student(id, name, dept, marks);
                    controller.addStudent(s);
                    break;

                case 2: // View Students
                    List<Student> students = controller.getAllStudents();
                    System.out.println("ID\tName\tDepartment\tMarks");
                    for (Student st : students) {
                        System.out.println(st.getStudentId() + "\t" +
                                           st.getName() + "\t" +
                                           st.getDepartment() + "\t" +
                                           st.getMarks());
                    }
                    break;

                case 3: // Update Student
                    System.out.print("Enter Student ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("New Department: ");
                    String newDept = sc.nextLine();
                    System.out.print("New Marks: ");
                    double newMarks = sc.nextDouble();
                    sc.nextLine();
                    Student updatedStudent = new Student(updateId, newName, newDept, newMarks);
                    controller.updateStudent(updatedStudent);
                    break;

                case 4: // Delete Student
                    System.out.print("Enter Student ID to delete: ");
                    int delId = sc.nextInt();
                    sc.nextLine();
                    controller.deleteStudent(delId);
                    break;

                case 5: // Exit
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
