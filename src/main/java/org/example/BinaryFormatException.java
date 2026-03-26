package org.example;

/**
 * Exception class for use with throwing errors for Binary Format Conversion
 */
public class BinaryFormatException extends NumberFormatException {

    // default constructor just to avoid bugs
    public BinaryFormatException() {
        super();
    }

    // constructor for message
    public BinaryFormatException(String message) {
        super(message);
    }
}
