package io.javabrains.reactiveworkshop;

import java.io.IOException;

public class Exercise7 {


    public static void main(String[] args) throws IOException {

        // Use ReactiveSources.intNumberMono() and ReactiveSources.userMono()

        // Print all values from intNumbersFlux that's greater than 5
        // TODO: Write code here
//        ReactiveSources.intNumbersFlux()
//                .filter(i -> i > 5)
//                .log()
//                .subscribe(System.out::println);

        // Print 10 times each value from intNumbersFlux that's greater than 5
        // TODO: Write code here
//        ReactiveSources.intNumbersFlux()
//                .filter(i -> i > 5)
//                .log()
//                .map(i -> i * 10)
//                .subscribe(System.out::println);
//
//        // Print 10 times each value from intNumbersFlux for the first 3 numbers emitted that's greater than 5
//        // TODO: Write code here
//        ReactiveSources.intNumbersFlux()
//                .filter(i -> i > 5)
//                .take(3)
//                .map(i -> i * 10)
//                .subscribe(System.out::println);
//
//        // Print each value from intNumbersFlux that's greater than 20. Print -1 if no elements are found
//        // TODO: Write code here
//        ReactiveSources.intNumbersFlux()
//                .filter(i -> i > 20)
//                .defaultIfEmpty(-1)
//                .subscribe(System.out::println);


        // Switch ints from intNumbersFlux to the right user from userFlux
        // TODO: Write code here
//        ReactiveSources.intNumbersFlux()
//                .flatMap(id -> ReactiveSources.userFlux().filter(user -> user.getId() == id))
//                .subscribe(element -> System.out.println(element.getFirstName()));

        // Print only distinct numbers from intNumbersFluxWithRepeat
        // TODO: Write code here
        ReactiveSources.intNumbersFluxWithRepeat()
                .distinct()
                .log()
                .subscribe(System.out::println);
        System.out.println("Distinct numbers");

        // Print from intNumbersFluxWithRepeat excluding immediately repeating numbers
        // TODO: Write code here
        ReactiveSources.intNumbersFluxWithRepeat()
                .distinctUntilChanged()
                .log()
                .subscribe(System.out::println);

        System.out.println("Press a key to end");
        System.in.read();
    }

}
