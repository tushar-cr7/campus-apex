import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in the database.");
            return;
        }
        System.out.println("\n--- campus-apex Student List ---");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println("--------------------------------");
    }

    public Student searchStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public boolean deleteStudent(int id) {
        Student studentToRemove = searchStudent(id);
        if (studentToRemove != null) {
            students.remove(studentToRemove);
            return true;
        }
        return false;
    }
    
    public boolean updateStudent(int id, String newName, String newMajor, double newGpa) {
        Student studentToUpdate = searchStudent(id);
        if (studentToUpdate != null) {
            studentToUpdate.setName(newName);
            studentToUpdate.setMajor(newMajor);
            studentToUpdate.setGpa(newGpa);
            return true;
        }
        return false;
    }
}