// src/GradeManager.java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Optional;

class GradeManager {
    private ArrayList<Student> students = new ArrayList<>();
    private int nextId = 1;

    public Student addStudent(String name, double mark) {
        Student s = new Student(nextId++, name, mark);
        students.add(s);
        return s;
    }

    public boolean removeStudent(int id) {
        return students.removeIf(s -> s.getId() == id);
    }

    public boolean updateStudent(int id, String newName, double newMark) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(newName);
                s.setMark(newMark);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public double getAverage() {
        if (students.isEmpty()) return 0.0;
        double sum = 0.0;
        for (Student s : students) sum += s.getMark();
        return sum / students.size();
    }

    public Optional<Student> getHighest() {
        return students.stream().max(Comparator.comparingDouble(Student::getMark));
    }

    public Optional<Student> getLowest() {
        return students.stream().min(Comparator.comparingDouble(Student::getMark));
    }

    public void displaySummary() {
        System.out.println("------ Students Summary ------");
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("------------------------------");
        System.out.printf("Average: %.2f%n", getAverage());
        getHighest().ifPresent(s -> System.out.printf("Highest: %s (%.2f)%n", s.getName(), s.getMark()));
        getLowest().ifPresent(s -> System.out.printf("Lowest: %s (%.2f)%n", s.getName(), s.getMark()));
    }
}
