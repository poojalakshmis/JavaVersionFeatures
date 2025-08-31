package org.example;

sealed interface Shape permits Circle, Square {}

final class Circle implements Shape {}
final class Square implements Shape {}

public class Java15Features {
    public static void main(String[] args) {
        Shape s = new Circle();
        System.out.println(s.getClass().getSimpleName());
    }
}
