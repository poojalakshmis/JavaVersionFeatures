package org.example;
import java.util.*;
import java.util.stream.*;

public class Java8Features{

    public static void main(String[] args) {
        // Lambda & Streams
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Amie");
        names.stream()
                .filter(n -> n.startsWith("A")& n.endsWith("e"))
                .forEach(System.out::println);

        // Optional
        Optional<String> name = names.stream().findFirst();
        System.out.println(name.orElse("No Name"));
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        numbers.stream().filter(n -> n * 2 == 4 ).forEach(System.out::println);
        // Date & Time API
        System.out.println(java.time.LocalDate.now());
    }
}
