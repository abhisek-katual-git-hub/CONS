package SAPI.Day3;

public class Student {
    Student(){}
    String department;
    String name;
    int marks;

    public Student(String department, String name, int marks) {
        this.department = department;
        this.name = name;
        this.marks = marks;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "department='" + department + '\'' +
                ", name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}