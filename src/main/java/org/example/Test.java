package org.example;

import java.util.Scanner;

// bin2Dec method with throwable error
// This program either converts a binary string to a decimal number or throws
// a BinaryFormatException
// Chad Swift
// SDEV200-50P
// Module 2 Assignment 3

/**
 * Test Class for storing and testing bin2Dec method
 */
public class Test {
    public static void main(String[] args) {
        // create scanner
        Scanner input = new Scanner(System.in);

        // call bin2Dec on next string input
        System.out.println(bin2Dec(input.next()));
    }

    /**
     * @param binaryString any string that can be converted to a decimal
     * @return double that serves as a decimal number
     * @throws BinaryFormatException a custom exception for binary number conversion
     */
    public static double bin2Dec(String binaryString) throws BinaryFormatException {
        // variable
        int binary;
        try {
            // try to parse the binary string into a decimal
            binary = Integer.parseInt(binaryString, 2);
        } catch (NumberFormatException e) {
            // if it fails it will throw a
            // NumberFormatException, but we want to throw a custom error
            throw new BinaryFormatException("Not a binary number!");
        }
        // return the converted binary if we get down this far
        return binary;
    }
}