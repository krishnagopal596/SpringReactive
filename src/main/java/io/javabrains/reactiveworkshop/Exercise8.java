package io.javabrains.reactiveworkshop;

import reactor.core.publisher.Flux;

import java.io.IOException;

public class Exercise8 {


    public static void main(String[] args) throws IOException {

        // Use ReactiveSources.intNumbersFluxWithException()

        // Print values from intNumbersFluxWithException and print a message when error happens
        // TODO: Write code here
//        ReactiveSources.intNumbersFluxWithException().subscribe(
//                num -> System.out.println(num),
//                error ->  System.out.println("Error happened"));
//        ReactiveSources.intNumbersFluxWithException()
//                .doOnError(error -> System.out.println("Error happened" + error.getMessage()))
//                .subscribe(element -> System.out.println(element));
        // Print values from intNumbersFluxWithException and continue on errors
        // TODO: Write code here
        ReactiveSources.intNumbersFluxWithException()
                .onErrorContinue((error, item) -> System.out.println("Error Thrown: " + error.getMessage() + " Item: " + item))
                .subscribe(element -> System.out.println(element));

        // Print values from intNumbersFluxWithException and when errors
        // happen, replace with a fallback sequence of -1 and -2
        // TODO: Write code here
        ReactiveSources.intNumbersFluxWithException()
                .onErrorResume(err -> Flux.just(-1, -2))
                .subscribe(element -> System.out.println(element));


        System.out.println("Press a key to end");
        System.in.read();
    }

}
