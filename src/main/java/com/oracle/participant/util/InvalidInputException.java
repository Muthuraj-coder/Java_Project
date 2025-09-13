package com.oracle.participant.util;

/**
 * Custom exception class used to throw validation errors when input data is invalid.
 */
public class InvalidInputException extends Exception {
    private String message;

    public InvalidInputException() {
        super();
    }

    public InvalidInputException(String message) {
        super(message);
        this.message = message;
    }

    @Override
    public String toString() {
        return "InvalidInputException: " + message;
    }
}
