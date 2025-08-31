package org.example;
sealed interface Animal permits Dog, Cat {}
final class Dog implements Animal {}
final class Cat implements Animal {}

public class Java17Features {
    public static void main(String[] args) {
        Animal a = new Dog();

        String result = switch (a) {
            case Dog d -> "It's a Dog";
            case Cat c -> "It's a Cat";
        };
        System.out.println(result);
    }
}
