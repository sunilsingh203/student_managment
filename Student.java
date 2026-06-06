import java.util.ArrayList;

public class Student {
    private int roll_no;
    private int Course_id;
    private String Name;

    public Student( String Name,int roll_no ,int Course_id){
        this.Course_id = Course_id;
        this.Name = Name;
        this.roll_no = roll_no;
        
    }
    public Student(String Name, int roll_no){
        this.roll_no = roll_no;
        this.Name = Name;
        
    }

  
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        StringBuilder st = new StringBuilder();
        for(Student student:this.students){
            st.append(student.Name);
            st.append("/n ");
        }
        return st.toString();
    }

}
