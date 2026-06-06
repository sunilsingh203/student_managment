import java.util.ArrayList;
import java.util.Optional;

import Expection.DuplicateStudentExpection;
import Expection.StudentNotFoundExpection;

public class StudentManagementSystem {

    private ArrayList<Student> students;

    public StudentManagementSystem() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student)
            throws DuplicateStudentExpection {

        for (Student s : students) {

            if (s.getRollNo() == student.getRollNo()) {
                throw new DuplicateStudentExpection(
                        "Student with roll number "
                                + student.getRollNo()
                                + " already exists.");
            }
        }

        students.add(student);
    }

    public Student searchStudent(int rollNo)
            throws StudentNotFoundExpection {

        return students.stream()
                .filter(student -> student.getRollNo() == rollNo)
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundExpection(
                        "Student with roll number "
                                + rollNo
                                + " not found."));
    }

    public void removeStudent(int rollNo)
            throws StudentNotFoundExpection {
            
        Student student = searchStudent(rollNo);

        students.remove(student);
    }

    public void changeCourse(int rollNo, int newCourseId)
            throws StudentNotFoundExpection {

        Student student = searchStudent(rollNo);

        student.setCourseId(newCourseId);
    }

    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }
}