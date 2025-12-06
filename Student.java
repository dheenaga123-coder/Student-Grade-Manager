// src/Student.java
class Student {
    private int id;
    private String name;
    private double mark;

    public Student(int id, String name, double mark) {
        this.id = id;
        this.name = name;
        this.mark = mark;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getMark() { return mark; }

    public void setName(String name) { this.name = name; }
    public void setMark(double mark) { this.mark = mark; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Mark: %.2f", id, name, mark);
    }
}
