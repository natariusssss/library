import java.io.*;
import java.util.List;

/**
 * Обрабатывает сохранение и загрузку книг в/из текстового файла.
 * Формат строки: название;автор;isbn;год
 */
public class BookFileHandler {
    public static final String FILENAME = "library.txt";
    private static final String DELIMITER = ";";

    /** Сохраняет все книги в файл. */
    public static void saveLibrary(Library library) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILENAME))) {
            for (Book book : library.getAllBooks()) {
                writer.write(String.join(DELIMITER,
                        book.getTitle(),
                        book.getAuthor(),
                        book.getIsbn(),
                        String.valueOf(book.getYear())));
                writer.newLine();
            }
        }
    }

    /** Загружает книги из файла в библиотеку. */
    public static void loadLibrary(Library library) throws IOException {
        library.clear();
        File file = new File(FILENAME);
        if (!file.exists()) {
            System.out.println("Файл " + FILENAME + " не найден. Создайте первую книгу.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILENAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(DELIMITER);
                if (parts.length != 4) continue; // пропускаем повреждённые строки
                try {
                    String title = parts[0];
                    String author = parts[1];
                    String isbn = parts[2];
                    int year = Integer.parseInt(parts[3]);
                    library.addBook(new Book(title, author, isbn, year));
                } catch (NumberFormatException e) {
                    System.err.println("Некорректный год в строке: " + line);
                }
            }
        }
    }
}