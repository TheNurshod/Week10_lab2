public class FileChecker {
    public static void main(String[] args) {
        System.out.println("=== Student File Operations ===");
        System.out.println("1. Running Writer...");
        StudentFileWriter.main(new String[0]);

        System.out.println("\n2. Running Reader...");
        StudentFileReader.main(new String[0]);
    }
}