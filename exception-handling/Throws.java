import java.io.*;

public class Throws {
    public static void bacaFile() throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
            String line = reader.readLine();
            if (line != null) {
                System.out.println(line);
            } else {
                System.out.println("File kosong.");
            }
        } 
    }

    public static void main(String[] args) {
        try {
            bacaFile();
        } catch (IOException e) {
            System.out.println("Terjadi error saat membaca file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}