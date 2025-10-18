import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- campus-apex DBMS Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student Details");
            System.out.println("5. Delete Student by ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1:
                    addStudentMenu(manager, scanner);
                    break;
                case 2:
                    manager.viewAllStudents();
                    break;
                case 3:
                    searchStudentMenu(manager, scanner);
                    break;
                case 4:
                    updateStudentMenu(manager, scanner);
                    break;
                case 5:
                    deleteStudentMenu(manager, scanner);
                    break;
                case 6:
                    System.out.println("Exiting campus-apex. Goodbye! 👋");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6);
        
        scanner.close();
    }

    private static void addStudentMenu(StudentManager manager, Scanner scanner) {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Student Major: ");
        String major = scanner.nextLine();
        System.out.print("Enter Student GPA: ");
        double gpa = scanner.nextDouble();
        scanner.nextLine();

        Student newStudent = new Student(id, name, major, gpa);
        manager.addStudent(newStudent);
    }

    private static void searchStudentMenu(StudentManager manager, Scanner scanner) {
        System.out.print("Enter ID to search: ");
        int idToSearch = scanner.nextInt();
        scanner.nextLine();
        
        Student foundStudent = manager.searchStudent(idToSearch);
        if (foundStudent != null) {
            System.out.println("\nStudent Found: " + foundStudent);
        } else {
            System.out.println("Student with ID " + idToSearch + " not found.");
        }
    }

    private static void deleteStudentMenu(StudentManager manager, Scanner scanner) {
        System.out.print("Enter ID to delete: ");
        int idToDelete = scanner.nextInt();
        scanner.nextLine();

        if (manager.deleteStudent(idToDelete)) {
            System.out.println("Student with ID " + idToDelete + " deleted successfully.");
        } else {
            System.out.println("Student with ID " + idToDelete + " not found.");
        }
    }
    
    private static void updateStudentMenu(StudentManager manager, Scanner scanner) {
        System.out.print("Enter ID of student to update: ");
        int idToUpdate = scanner.nextInt();
        scanner.nextLine();
        
        Student existingStudent = manager.searchStudent(idToUpdate);
        if (existingStudent == null) {
            System.out.println("Student with ID " + idToUpdate + " not found.");
            return;
        }

        System.out.println("Updating Student: " + existingStudent);
        
        System.out.print("Enter New Name (" + existingStudent.getName() + "): ");
        String newName = scanner.nextLine();
        if (newName.isEmpty()) newName = existingStudent.getName(); 
        
        System.out.print("Enter New Major (" + existingStudent.getMajor() + "): ");
        String newMajor = scanner.nextLine();
        if (newMajor.isEmpty()) newMajor = existingStudent.getMajor();
        
        System.out.print("Enter New GPA (" + existingStudent.getGpa() + "): ");
        String gpaInput = scanner.nextLine();
        double newGpa = existingStudent.getGpa();
        if (!gpaInput.isEmpty()) {
            try {
                newGpa = Double.parseDouble(gpaInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid GPA format. Keeping old GPA.");
            }
        }
        
        if (manager.updateStudent(idToUpdate, newName, newMajor, newGpa)) {
            System.out.println("Student details updated successfully.");
        } else {
             System.out.println("Error during update.");
        }
    }
}