import java.io.*;
import java.util.ArrayList;
import java.util.List;


public class StudentManagementSystem {
    private List<Student> students;
    private String dataFile;

    public StudentManagementSystem(String dataFile) {
        this.dataFile = dataFile;
        this.students = new ArrayList<>();

        loadStudents();
    }


    public boolean addStudent(Student student) {
        for (Student s : students) {
            if (s.getRollNumber() == student.getRollNumber()) {
                System.out.println("Error: A student with roll number " + student.getRollNumber() + " already exists.");
                return false; 
            }
        }
        students.add(student);
        System.out.println("✅ Student added successfully.");
        return true; 
    }


    public boolean removeStudent(int rollNumber) {
        Student studentToRemove = searchStudent(rollNumber);
        if (studentToRemove != null) {
            students.remove(studentToRemove);
            System.out.println("✅ Student removed successfully.");
            return true;
        }
        System.out.println("Error: Student with roll number " + rollNumber + " not found.");
        return false;
    }

   
    public Student searchStudent(int rollNumber) {
        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                return student;
            }
        }
        return null; 
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
        } else {
            System.out.println("\n--- All Students ---");
            for (Student student : students) {
                System.out.println(student);
            }
            System.out.println("--------------------");
        }
    }

    
    public void saveStudents() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(dataFile))) {
            oos.writeObject(students);
            System.out.println("Data saved successfully to " + dataFile);
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    
    @SuppressWarnings("unchecked")
    private void loadStudents() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(dataFile))) {
            students = (List<Student>) ois.readObject();
            System.out.println("Data loaded successfully from " + dataFile);
        } catch (FileNotFoundException e) {
            System.out.println("Data file not found. Starting with an empty student list.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading students: " + e.getMessage());
        }
    }
}