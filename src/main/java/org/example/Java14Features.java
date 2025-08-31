package org.example;

public class Java14Features {
    record Person(String name, int age) {}

    public static void main(String[] args) {
        Object obj = "Hello";

        if (obj instanceof String s) {
            System.out.println(s.toUpperCase());
        }

        Person p = new Person("Alice", 30);
        System.out.println(p.name());
    }
}