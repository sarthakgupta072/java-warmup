package org.example.concurrency.basics;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

enum State {
    CLOSED,
    OPEN,
    HALF_OPEN
}

public class AtomicSyntax {
//    Atomic increment

    AtomicInteger atomicInteger = new AtomicInteger(0);
    AtomicReference<State> ref = new AtomicReference<>(State.OPEN);

    public void increment() {
        atomicInteger.incrementAndGet();
    }

    public int get() {
        return atomicInteger.get();
    }

    public void changeOpenToClose() {
        ref.set(State.CLOSED);
        System.out.println(ref.get());
    }

    public static void main(String[] args) {
        AtomicSyntax atomicSyntax = new AtomicSyntax();
        atomicSyntax.changeOpenToClose();

    }
}
