public class Main {
    public static void main(String[] args) {
        System.out.println("Wellcome to the Student Managment System ");
        Student student = new Student("Sunil",100,34223);
        Student student2 = new Student("Sdsl",1200,34223);
        student.addStudent(student);
        student.addStudent(student2);
        System.out.println(student);
    }
}
