package org.example;

import java.util.List;
import java.util.stream.Stream;

public class java16Features {
    record Point(int x, int y) {}

    public static void main(String[] args) {
        List<Integer> list = Stream.of(1, 2, 3).toList();
        System.out.println(list);

        Point p = new Point(10, 20);
        System.out.println(p);
    }
}
