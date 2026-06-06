package Expection;

public class StudentNotFoundExpection extends RuntimeException {
    public StudentNotFoundExpection(String Message){
        super(Message);
    }
}
