import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> students;

    public StudentManager() {
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public boolean removeStudent(String id) {
        return students.removeIf(s -> s.getId().equals(id));
    }

    public Student findStudent(String id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void printAllStudents() {
        System.out.println("=== Student List ===");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();

        manager.addStudent(new Student("001", "Alice", 20, 95.5));
        manager.addStudent(new Student("002", "Bob", 21, 88.0));
        manager.addStudent(new Student("003", "Charlie", 19, 92.3));

        System.out.println("All Students:");
        manager.printAllStudents();

        System.out.println("\nFind Student 001:");
        Student found = manager.findStudent("001");
        if (found != null) {
            System.out.println(found);
        }

        manager.removeStudent("002");
        System.out.println("\nAfter removing Bob:");
        manager.printAllStudents();
    }
}