
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {

        FileManager manager = new FileManager(Paths.get("Data/Books.txt"));
        ArrayList<Book> library = new ArrayList<>();
        library.add(new Book("book", "author", 2001));
        //library = manager.loadFromFile();
        printAllBooks(library);

        manager.saveToFile(library);
    }

    public static void printAllBooks(ArrayList<Book> library) {
        for(Book b: library) System.out.println(b);
    }
}