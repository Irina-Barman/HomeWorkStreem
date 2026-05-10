package org.example;


import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < 1000; i++) {
            numbers.add((int) (Math.random() * 100) + 100);
        }

        List<String> list = numbers.stream()
                .filter((integer) -> integer % 10 == 0)
                .map(Math::sqrt)
                .map(sqrt -> "Корень: " + sqrt)
                .toList();

        list.forEach(System.out::println);

    }

}


