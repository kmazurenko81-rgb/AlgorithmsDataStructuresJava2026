package HashMap;
import java.util.HashMap;

public class GradeBook {
    private HashMap<String, Student> students;
    public GradeBook() {
        students = new HashMap<>();
    }
    public void addStudent(Student student) {
        if (students.containsKey(student.getID())) {
            System.out.println("Студент з таким ID вже існує");
        } else {
            students.put(student.getID(), student);
            System.out.println("Студента успішно додано");
        }
    }
    public void removeStudent(String ID) {
        if (students.remove(ID) != null) {
            System.out.println("Студента успішно видалено");
        } else {
            System.out.println("Студента з таким ID не знайдено");
        }
    }
    public Student findStudent(String ID) {
        return students.get(ID);
    }
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("Список студентів порожній");
        } else {
            System.out.println("\nСписок усіх студентів:");

            for (Student student : students.values()) {
                System.out.println(student);
            }
        }
    }
}
