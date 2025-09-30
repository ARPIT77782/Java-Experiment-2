import java.util.*;

class Student {
    private String name;
    private double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() { return name; }
    public double getMarks() { return marks; }

    @Override
    public String toString() {
        return String.format("Student{name='%s', marks=%.2f}", name, marks);
    }
}

public class StudentFiltering {
    public static void main(String[] args) {
   
        List<Student> students = Arrays.asList(
            new Student("Arpit", 82),
            new Student("Amit", 65),
            new Student("Riya", 90),
            new Student("Karan", 74),
            new Student("Neha", 88)
        );

        System.out.println("Students scoring above 75%, sorted by marks:");
        students.stream()
                .filter(s -> s.getMarks() > 75)   
                .sorted(Comparator.comparingDouble(Student::getMarks)) 
                .map(Student::getName)            
                .forEach(System.out::println);    
    }
}

