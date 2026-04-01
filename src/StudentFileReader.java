import java.io.*;
import java.util.Scanner;

public class StudentFileReader {
    public static void main(String[] args) {
        File f = new File("students.txt");
        int total = 0;

        System.out.printf("              ", "Name", "GPA", "Major");

        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] p = line.split("\\s+");
                if (p.length >= 4) {
                    String name = p[0] + " " + p[1];
                    double gpa = Double.parseDouble(p[2]);
                    String major = p[3];

                    System.out.printf("              ", name, gpa, major);
                    total++;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: students.txt not found. Please run StudentFileWriter first.");
        } catch (Exception e) {
            System.out.println("Error reading file");
        }

        System.out.println("\nTotal students: " + total);
    }
}