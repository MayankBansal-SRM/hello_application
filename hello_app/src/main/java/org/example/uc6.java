package org.example;
public class uc6{
    public static void main(String[] args) {
        // Step 1: Detect missing arguments
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Step 2: Initialize StringBuilder
            StringBuilder nameBuilder = new StringBuilder();

            // Step 3: Iterate using the enhanced for loop
            for (String name : args) {
                // Unconditionally append the name and the delimiter
                nameBuilder.append(name).append(", ");
            }

            // Step 4: Clean up the trailing delimiter using substring()
            // We know the length is > 0 because of our initial args.length check
            String finalNames = nameBuilder.substring(0, nameBuilder.length() - 2);

            // Step 5: Print the final greeting
            System.out.println("Hello, " + finalNames + "!");
        }
    }
}