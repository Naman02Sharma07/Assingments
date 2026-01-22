package ass3;
import java.io.*;

public class q1 {
    public static void main(String[] args) {
        File s = new File("");      // any binary file
        File d = new File("");

        try {
            FileInputStream input_file = new FileInputStream(s);
            FileOutputStream output_file = new FileOutputStream(d);

            int data;

            input_file.close();
            output_file.close();

            System.out.println("Binary file copied successfully.");
            System.out.println("Original size: " + s.length() + " bytes");
            System.out.println("Copied size: " + d.length() + " bytes");

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println("Error while copying file.");
        }
    }
}
