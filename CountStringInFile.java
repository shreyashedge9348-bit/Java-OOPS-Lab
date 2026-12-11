import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Q18_CountStringInFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string to search: ");
        String target = sc.nextLine();

        if (target.isEmpty()) {
            System.out.println("Search string cannot be empty.");
            sc.close();
            return;
        }

        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("Myfile.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                int index = 0;
                while ((index = line.indexOf(target, index)) != -1) {
                    count++;
                    index += target.length(); // Count non-overlapping occurrences.
                }
            }
            System.out.println("Occurrences of \"" + target + "\" = " + count);
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
            System.out.println("Keep Myfile.txt in the program's working directory.");
        }
        sc.close();
    }
}
