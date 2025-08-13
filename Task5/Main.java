import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        final String DATA_FILE = "students.dat";
        StudentManagementSystem sms = new StudentManagementSystem(DATA_FILE);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add a new Student");
            System.out.println("2. Remove a Student");
            System.out.println("3. Search for a Student");
            System.out.println("4. Display all Students");
            System.out.println("5. Exit and Save");
            System.out.print("Please enter your choice: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); 

                switch (choice) {
                    case 1:
                        
                        System.out.print("Enter student's name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter student's roll number: ");
                        int rollNumber = scanner.nextInt();
                        scanner.nextLine(); 

                        System.out.print("Enter student's grade: ");
                        String grade = scanner.nextLine();

                        
                        if (name.trim().isEmpty() || grade.trim().isEmpty()) {
                            System.out.println("❌ Error: Name and grade cannot be empty.");
                        } else {
                            sms.addStudent(new Student(name, rollNumber, grade));
                        }
                        break;

                    case 2:
                        
                        System.out.print("Enter the roll number of the student to remove: ");
                        int rollToRemove = scanner.nextInt();
                        sms.removeStudent(rollToRemove);
                        break;

                    case 3:
                        
                        System.out.print("Enter the roll number of the student to search: ");
                        int rollToSearch = scanner.nextInt();
                        Student foundStudent = sms.searchStudent(rollToSearch);
                        if (foundStudent != null) {
                            System.out.println("✅ Student Found: " + foundStudent);
                        } else {
                            System.out.println("❌ Student not found.");
                        }
                        break;

                    case 4:
                        
                        sms.displayAllStudents();
                        break;

                    case 5:
                        
                        sms.saveStudents();
                        System.out.println("Exiting the application. Goodbye! 👋");
                        scanner.close();
                        return; 

                    default:
                        System.out.println("❌ Invalid choice. Please enter a number between 1 and 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input. Please enter a valid number for your choice.");
                scanner.nextLine(); 
            }
        }
    }
}