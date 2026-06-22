package org.example.basics;

public class EnumSyntax {
    static enum Status {
        NEW,
        IN_PROGRESS,
        DONE
    }

    public static void main(String[] args) {
        Status status = Status.DONE;
    }
}
