import java.util.Scanner;

import Expection.DuplicateStudentExpection;
import Expection.StudentNotFoundExpection;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms =
                new StudentManagementSystem();

        while (true) {

            System.out.println("\n====== STUDENT MANAGEMENT SYSTEM ======");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Change Course");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:

                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Roll Number: ");
                        int rollNo = sc.nextInt();

                        System.out.print("Enter Course ID: ");
                        int courseId = sc.nextInt();

                        Student student =
                                new Student(name, rollNo, courseId);

                        sms.addStudent(student);

                        System.out.println(
                                "Student Added Successfully!");

                        break;

                    case 2:

                        System.out.print(
                                "Enter Roll Number to Search: ");

                        int searchRoll = sc.nextInt();

                        Student found =
                                sms.searchStudent(searchRoll);

                        System.out.println(found);

                        break;

                    case 3:

                        System.out.print(
                                "Enter Roll Number to Remove: ");

                        int removeRoll = sc.nextInt();

                        sms.removeStudent(removeRoll);

                        System.out.println(
                                "Student Removed Successfully!");

                        break;

                    case 4:

                        System.out.print(
                                "Enter Roll Number: ");

                        int updateRoll = sc.nextInt();

                        System.out.print(
                                "Enter New Course ID: ");

                        int newCourse = sc.nextInt();

                        sms.changeCourse(
                                updateRoll,
                                newCourse);

                        System.out.println(
                                "Course Updated Successfully!");

                        break;

                    case 5:

                        sms.displayStudents();

                        break;

                    case 6:

                        System.out.println(
                                "Thank you for using the system.");

                        sc.close();
                        System.exit(0);

                    default:

                        System.out.println(
                                "Invalid Choice!");
                }

            } catch (DuplicateStudentExpection e) {

                System.out.println(
                        "Error: " + e.getMessage());

            } catch (StudentNotFoundExpection e) {

                System.out.println(
                        "Error: " + e.getMessage());

            } catch (Exception e) {

                System.out.println(
                        "Invalid Input. Please try again.");
                sc.nextLine();
            }
        }
    }
}