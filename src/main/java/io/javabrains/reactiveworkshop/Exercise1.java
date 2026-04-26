package io.javabrains.reactiveworkshop;

public class Exercise1 {

    public static void main(String[] args) {

        // Use StreamSources.intNumbersStream() and StreamSources.userStream()

        // Print all numbers in the intNumbersStream stream
        // TODO: Write code here
//        StreamSources.intNumbersStream().forEach(element -> System.out.println(element));
//
//        // Print numbers from intNumbersStream that are less than 5
//        // TODO: Write code here
//        StreamSources.intNumbersStream().filter(i -> i < 5).forEach(element -> System.out.println(element));
//
//        // Print the second and third numbers in intNumbersStream that's greater than 5
//        // TODO: Write code here
//        StreamSources.intNumbersStream().filter(i -> i > 5).skip(1).limit(2).forEach(element -> System.out.println(element));

        //  Print the first number in intNumbersStream that's greater than 5.
        //  If nothing is found, print -1
        // TODO: Write code here
//        Integer firstNumber = StreamSources.intNumbersStream().filter(i -> i > 5).findFirst().orElse(-1);
//        System.out.println(firstNumber);
//
//        // Print first names of all users in userStream
//        // TODO: Write code here
//        StreamSources.userStream().map(User::getFirstName).forEach(System.out::println);

        // Print first names in userStream for users that have IDs from number stream
        // TODO: Write code here
        System.out.println("Method 1");
        StreamSources.userStream()
                .filter(user -> StreamSources.intNumbersStream()
                        .anyMatch(i -> i == user.getId()))
                .map(User::getFirstName)
                .forEach(System.out::println);

        System.out.println("Method 2");
        StreamSources.intNumbersStream()
                .flatMap(id -> StreamSources.userStream().filter(user -> user.getId() == id))
                .map(User::getFirstName)
                .forEach(System.out::println);
    }

}
