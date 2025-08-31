package org.example;

public class Java19Features {
    public static void main(String[] args) throws Exception {
        Thread.startVirtualThread(() -> {
            System.out.println("Hello from virtual thread!");
        }).join();
    }
}