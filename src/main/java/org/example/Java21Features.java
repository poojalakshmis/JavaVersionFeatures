package org.example;

import java.util.ArrayList;
import java.util.SequencedCollection;

public class Java21Features     {
    record Point(int x, int y) {}

    public static void main(String[] args) throws Exception {
        // Virtual Threads
        try (var executor = java.util.concurrent.Executors.newVirtualThreadPerTaskExecutor()) {
            executor.submit(() -> System.out.println("Running in virtual thread!"));
        }

        // Record Patterns + switch
        Object obj = new Point(10, 20);
        switch (obj) {
            case Point(int x, int y) -> System.out.println("Point: " + x + "," + y);
            default -> System.out.println("Unknown");
        }

        // Sequenced Collections
        SequencedCollection<String> list = new ArrayList<>();
        list.addFirst("A");
        list.addLast("B");
        System.out.println(list.getFirst() + " - " + list.getLast());
    }
}

