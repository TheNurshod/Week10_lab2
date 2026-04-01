import java.io.*;

public class StudentFileWriter {
    public static void main(String[] args) {
        File f = new File("students.txt");
        if (f.exists()) {
            System.out.println("Warning: students.txt already exists. It will be overwritten.");
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter("students.txt"))) {
            pw.println("Ali Karimov 3.85 ComputerScience");
            pw.println("Diyorbek jorayev 3.1 Calculus");
            pw.println("Yusuf Batirbayev 3.67 Physics");
            pw.println("Sarvarbek 4.00 ACs");
            pw.println("Jahongir  3.45 History of Uzbekistan");
            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file");
        }
    }
}