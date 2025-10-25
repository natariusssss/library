import java.util.*;
import java.util.stream.Collectors;

/**
 * Управляет коллекцией книг: добавление, поиск, редактирование (через ISBN).
 */
public class Library {
    private final List<Book> books = new ArrayList<>();

    /** Добавляет новую книгу в библиотеку. */
    public void addBook(Book book) {
        books.add(book);
    }

    /** Возвращает неизменяемый список всех книг. */
    public List<Book> getAllBooks() {
        return Collections.unmodifiableList(books);
    }

    /** Выполняет поиск книг по заданным критериям. */
    public List<Book> searchBooks(String title, String author, String isbn, Integer year) {
        return books.stream()
                .filter(book -> book.matches(title, author, isbn, year))
                .collect(Collectors.toList());
    }

    /** Находит книгу по ISBN. Возвращает null, если не найдена. */
    public Book findBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    /** Удаляет книгу по ISBN. Возвращает true, если удалена. */
    public boolean removeBook(String isbn) {
        return books.removeIf(book -> book.getIsbn().equals(isbn));
    }

    /** Очищает библиотеку. */
    public void clear() {
        books.clear();
    }

    /** Возвращает количество книг. */
    public int size() {
        return books.size();
    }
}