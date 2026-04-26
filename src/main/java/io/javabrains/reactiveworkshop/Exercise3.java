package io.javabrains.reactiveworkshop;

import java.io.IOException;
import java.util.List;

public class Exercise3 {

    public static void main(String[] args) throws IOException {

        // Use ReactiveSources.intNumbersFlux()

        // Get all numbers in the ReactiveSources.intNumbersFlux stream
        // into a List and print the list and its size
        // TODO: Write code here
//        long start = System.nanoTime();
        List<Integer> listNumbers = ReactiveSources
                .intNumbersFlux()
                .log()
                .collectList().block();
        if (listNumbers != null) {
            listNumbers.forEach(number -> System.out.println(number));
        }
//        long finish = System.nanoTime();
//        long timeElapsed1 = finish - start;
//        System.out.println("Time elapsed1: " + timeElapsed1);


        long start1 = System.nanoTime();
        List<Integer> listNumbers1 = ReactiveSources.intNumbersFlux().toStream().toList();
        listNumbers1.forEach(number -> System.out.println(number));
        System.out.println("Size: " + listNumbers1.size());
        long finish1 = System.nanoTime();
        long timeElapsed2 = finish1 - start1;
        System.out.println("Time elapsed2: " + timeElapsed2);

        System.out.println("Press a key to end");
        System.in.read();
    }

}
