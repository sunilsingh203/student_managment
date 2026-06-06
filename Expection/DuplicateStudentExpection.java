package Expection;

public class DuplicateStudentExpection extends RuntimeException {
    public DuplicateStudentExpection(String Message){
        super(Message);
    }
}
