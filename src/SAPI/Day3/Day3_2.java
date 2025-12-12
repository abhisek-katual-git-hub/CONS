package SAPI.Day3;

import java.util.Arrays;
import java.util.List;

public class Day3_2 {
    public static void main(String[] args) {
//        Problem:
//        Given a list of integers, calculate:
//        sum of even numbers
//        sum of odd numbers
//        product of numbers divisible by 3
//        All in a single Stream pipeline.
        List<Integer> numbers = Arrays.asList(2, 3, 4, 5, 6, 9, 11, 12);
        int evenSum = numbers.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
        int oddSum = numbers.stream()
                .filter(n -> n % 2 != 0)
                .mapToInt(Integer::intValue)
                .sum();
        int prodctDivisbleBy3 = numbers.stream()
                .filter(n -> n % 3 == 0)
                .reduce(1, (a, b) -> a * b);
        System.out.println(new Summary(evenSum, oddSum, prodctDivisbleBy3));
    }
}
