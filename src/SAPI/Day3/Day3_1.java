package SAPI.Day3;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day3_1 {
    public static void main(String[] args) {
//        Task:
//        Group by department →
//        extract names of students scoring >= 60 →
//        convert names to uppercase →
//        return as a Map.
        List<Student> students = Arrays.asList(
                new Student("Computer Science", "Abhisek", 95),
                new Student("Computer Science", "Riya", 92),
                new Student("Mechanical", "Sourav", 76),
                new Student("Electrical", "Priya", 88),
                new Student("Electronics", "Rahul", 81),
                new Student("IT", "Suman", 30),
                new Student("Mechanical", "Amit", 72),
                new Student("IT", "Neha", 95)
        );
        Map<String, List<String>> stringListMap = students.stream()
                .filter(a -> a.getMarks() >= 60)
                .collect(
                        Collectors.groupingBy(
                                Student::getDepartment,
                                Collectors.mapping(
                                        s -> s.getName().toUpperCase(), Collectors.toList()
                                )
                        )
                );
        stringListMap.forEach(
                (a,b)-> System.out.println(a+ " @ "+b)
        );

    }
}
