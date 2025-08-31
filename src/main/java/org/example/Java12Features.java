package org.example;

public class Java12Features {
    public static void main(String[] args) {
        String day = "SUN";
        int result = switch (day) {
            case "MON", "TUE", "WED" -> 1;
            case "THU", "FRI" -> 2;
            default -> 3;
        };
        System.out.println(result);
    }
}