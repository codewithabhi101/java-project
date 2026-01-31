import java.util.ArrayList;

public class StudentDAO {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        // Avoid duplicate ID
        for (Student st : students) {
            if (st.getId() == s.getId()) {
                System.out.println("ID already exists!");
                return;
            }
        }

        students.add(s);
        System.out.println("Student Added Successfully!");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("\nID | Name | Age | Course");
        System.out.println("------------------------");

        for (Student s : students) {
            System.out.println(s);
        }
    }
}
