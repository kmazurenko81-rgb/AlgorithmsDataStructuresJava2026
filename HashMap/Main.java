package HashMap;
public class Main {
    public static void main(String[] args) {
        GradeBook gradeBook = new GradeBook();
        Student student1 = new Student("101", "Ксенія");
        Student student2 = new Student("102", "Максим");
        Student student3 = new Student("103", "Дар'я");
        student1.addGrade(90);
        student1.addGrade(85);
        student1.addGrade(95);
        student2.addGrade(93);
        student2.addGrade(88);
        student2.addGrade(92);
        student3.addGrade(100);
        student3.addGrade(95);
        student3.addGrade(98);
        gradeBook.addStudent(student1);
        gradeBook.addStudent(student2);
        gradeBook.addStudent(student3);
        gradeBook.displayAllStudents();
        System.out.println("\nПошук студента з ID 102:");
        Student foundStudent = gradeBook.findStudent("102");
        if (foundStudent != null) {
            System.out.println(foundStudent);
        } else {
            System.out.println("Студента не знайдено");
        }
        System.out.println("\nВидалення студента з ID 101:");
        gradeBook.removeStudent("101");
        gradeBook.displayAllStudents();
    }
}
