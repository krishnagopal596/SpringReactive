package io.javabrains.reactiveworkshop;

import org.reactivestreams.Subscription;
import reactor.core.publisher.BaseSubscriber;

import java.io.IOException;

public class Exercise5 {

    public static void main(String[] args) throws IOException {

        // Use ReactiveSources.intNumberMono() and ReactiveSources.userMono()

        // Subscribe to a flux using the error and completion hooks
//        // TODO: Write code here
//        ReactiveSources.intNumberMono().subscribe(
//                element -> System.out.println(element),
//                error -> System.out.println(error.getMessage()),
//                () -> System.out.println("Completed"));
//
//        ReactiveSources.userMono().subscribe(
//                user -> System.out.println(user),
//                error -> System.out.println(error.getMessage()),
//                () -> System.out.println("Completed"));

        // Subscribe to a flux using an implementation of BaseSubscriber
        // TODO: Write code here
        ReactiveSources.intNumbersFlux().subscribe(new MySubscriber<>());

        System.out.println("Press a key to end");
        System.in.read();
    }

}

class MySubscriber<Integer> extends BaseSubscriber<Integer> {

    @Override
    protected void hookOnSubscribe(Subscription subscription) {
        System.out.println("Subscribed");
        request(10);
    }

    @Override
    protected void hookOnNext(Integer value) {
        System.out.println(value);
        request(1);
    }

    @Override
    protected void hookOnComplete() {
        System.out.println("Completed");
    }

    @Override
    protected void hookOnError(Throwable throwable) {
        System.out.println(throwable.getMessage());
    }

}