import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Reader {

    private Scanner scanner; // scanner som håller filen öppen

    // Konstruktor tar filens sökväg
    public Reader(String path) throws FileNotFoundException {
        File file = new File(path);

        if (!file.exists()) {
            throw new FileNotFoundException("Filen hittades inte: " + file.getAbsolutePath());
        }

        this.scanner = new Scanner(file);
    }

    // Kollar om det finns fler rader
    public boolean hasNext() {
        return scanner.hasNextLine();
    }

    // Returnerar nästa rad
    public String next() {
        if (scanner.hasNextLine()) {
            return scanner.nextLine();
        } else {
            return null; // om ingen rad finns kvar
        }
    }

    // Stänger filen när man är klar
    public void close() {
        scanner.close();
    }
}
