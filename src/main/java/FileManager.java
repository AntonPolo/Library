import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class FileManager {
    private final Path file;

    public FileManager(Path file) {
        this.file = file;
    }

    public void saveToFile(ArrayList<Book> books) {
        Path parent = file.getParent();
        if (parent != null) {
            try{
                Files.createDirectories(parent);
            } catch(IOException e){
                System.out.println("Error creating directory " + e);
            }
        }

        try(BufferedWriter writer = Files.newBufferedWriter(this.file, StandardCharsets.UTF_8)) {
            for (Book book : books) {
                writer.write(book.getTitle() + ";" + book.getAuthor() + ";" + book.getYear());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }

    }

    public ArrayList<Book> loadFromFile() {
        ArrayList<Book> books = new ArrayList<>();
        try(BufferedReader reader = Files.newBufferedReader(this.file, StandardCharsets.UTF_8)) {
            String line;
            int i = 0;
            while((line = reader.readLine()) != null) {
                i++;
                String[] obj = line.split(";");
                if (obj.length != 3) continue;
                try {
                    int year = Integer.parseInt(obj[2].trim());
                    books.add(new Book(obj[0].trim(), obj[1].trim(), year));
                } catch (NumberFormatException ignored) {
                    System.out.println("Год не является числом! (Строка №" + i + ")\n");
                }
            }
        } catch (NoSuchFileException e) {
            return books;
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
        return books;
    }
}
