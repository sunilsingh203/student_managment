public class Student {

    private String name;
    private int rollNo;
    private int courseId;

    public Student(String name, int rollNo, int courseId) {
        this.name = name;
        this.rollNo = rollNo;
        this.courseId = courseId;
    }

    public String getName() {
        return name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", rollNo=" + rollNo +
                ", courseId=" + courseId +
                '}';
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Student other = (Student) obj;

        return rollNo == other.rollNo;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(rollNo);
    }
}