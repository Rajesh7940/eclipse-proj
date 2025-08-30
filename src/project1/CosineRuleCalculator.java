package project1;
/*
 * This program calculates angle gamma in degrees using the Cosine Rule for a triangle.
 * Inputs: Three command-line arguments representing side a, side b, and side c (in that order).
 * Data Type: Integer (positive non-zero values).
 * Range: All inputs must be positive non-zero integers.
 * Equation: cos(gamma) = (a^2 + b^2 - c^2) / (2ab), then gamma = acos(result) in degrees.
 * URL: https://www.google.com/search?q=cosine+rule
 * Student Name: [Your name]
 * Student ID: [Your ID]
 */
public class CosineRuleCalculator {
    public static void main(String[] args) {
        // Check if exactly 3 arguments are provided
        if (args.length != 3) {
            System.out.println("Error: Exactly 3 arguments (side a, side b, side c) are required.");
            System.exit(1);
        }

        // Declare variables for sides a, b, c
        int sideA;
        int sideB;
        int sideC;

        // Validate that all arguments are integers
        try {
            sideA = Integer.parseInt(args[0]);
            sideB = Integer.parseInt(args[1]);
            sideC = Integer.parseInt(args[2]);
        } catch (NumberFormatException e) {
            System.out.println("Error: All arguments must be integers.");
            System.exit(1);
            return;
        }

        // Validate that all sides are positive non-zero integers
        if (sideA <= 0 || sideB <= 0 || sideC <= 0) {
            System.out.println("Error: All sides must be positive non-zero integers.");
            System.exit(1);
        }

        // Apply the Cosine Rule: cos(gamma) = (a^2 + b^2 - c^2) / (2ab)
        double numerator = Math.pow(sideA, 2) + Math.pow(sideB, 2) - Math.pow(sideC, 2);
        double denominator = 2.0 * sideA * sideB;
        double cosGamma = numerator / denominator;

        // Calculate gamma in radians and convert to degrees
        double gammaRadians = Math.acos(cosGamma);
        double gammaDegrees = Math.toDegrees(gammaRadians);

        // Output the result to two decimal places
        System.out.printf("Angle gamma: %.2f degrees%n", gammaDegrees);
    } // End of main method
}