
import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    // CREATE
    public void addStudent(String id, String name, int age) {
        Student student = new Student(id, name, age);
        students.add(student);
        System.out.println("Student added successfully!");
    }

    // READ
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }

    // SEARCH
    public Student findStudent(String id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        return null;
    }

    // UPDATE
    public void updateStudent(String id, String name, int age) {
        Student student = findStudent(id);

        if (student != null) {
            student.setName(name);
            student.setAge(age);
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    // DELETE
    public void deleteStudent(String id) {
        Student student = findStudent(id);

        if (student != null) {
            students.remove(student);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }
}
