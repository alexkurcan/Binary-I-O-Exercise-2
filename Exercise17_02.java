/*
 * Name: Exercise17_02
 * Purpose: Write and read primitive data types to/from a binary file using DataOutputStream and DataInputStream.
 * Programmer: Alex Kurcan
 * Date: 1/13/2026
 */

import java.io.*;
import java.util.Date;

public class Exercise17_02 {

    public static void main(String[] args) throws IOException {

        // Simple data to save
        int[] numbers = {1, 2, 3, 4, 5};
        Date now = new Date();
        double value = 5.5;

        // --- WRITE DATA TO FILE ---
        DataOutputStream output =
                new DataOutputStream(new FileOutputStream("Exercise17_02.dat"));

        // Write each number
        for (int n : numbers) {
            output.writeInt(n);
        }

        // Write the date (as milliseconds)
        output.writeLong(now.getTime());

        // Write the double value
        output.writeDouble(value);

        output.close();
        System.out.println("Data written to file.");

        // --- READ DATA FROM FILE ---
        DataInputStream input =
                new DataInputStream(new FileInputStream("Exercise17_02.dat"));

        int[] readNumbers = new int[5];

        // Read the numbers back
        for (int i = 0; i < readNumbers.length; i++) {
            readNumbers[i] = input.readInt();
        }

        // Read the date
        long time = input.readLong();
        Date readDate = new Date(time);

        // Read the double
        double readValue = input.readDouble();

        input.close();

        // --- DISPLAY RESULTS ---
        System.out.print("Numbers: ");
        for (int n : readNumbers) {
            System.out.print(n + " ");
        }

        System.out.println();
        System.out.println("Date: " + readDate);
        System.out.println("Double: " + readValue);
    }
}
