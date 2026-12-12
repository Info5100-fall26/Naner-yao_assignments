import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class MyFileApp {
    public static void main(String[] args) {
        File file = new File("Final/myFile.txt");

       
        try {
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + file.getAbsolutePath());
            return;
        }


        try {
            boolean needNewline = file.length() > 0 && !endsWithNewline(file);
            FileWriter writer = new FileWriter(file, true);
            if (needNewline) {
                writer.write(System.lineSeparator());
            }
            writer.write("A new string");
            writer.close();
            System.out.println("\"A new string\" was written to myFile.txt");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

   
    static boolean endsWithNewline(File file) throws IOException {
        RandomAccessFile raf = new RandomAccessFile(file, "r");
        raf.seek(file.length() - 1);
        int last = raf.read();
        raf.close();
        return last == '\n' || last == '\r';
    }
}
