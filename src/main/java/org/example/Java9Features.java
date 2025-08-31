package org.example;

import java.util.stream.Stream;

public class Java9Features {
    public static void main(String[] args) {
        // Stream.ofNullable
        Stream.ofNullable(31).forEach(System.out::println);
        // takeWhile
        Stream.of(1,2,3,4,5,6)
                .takeWhile(n -> n > 2)
                .forEach(System.out::println);
        System.out.println(java.time.LocalDate.now());

    }
}
