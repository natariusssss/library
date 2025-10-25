/**
 * Представляет книгу в библиотеке.
 */
public class Book {
    private String title;      // Название книги
    private String author;     // Автор
    private String isbn;       // Уникальный ISBN
    private int year;          // Год издания

    /**
     * Конструктор книги.
     *
     * @param title  название
     * @param author автор
     * @param isbn   ISBN (уникальный идентификатор)
     * @param year   год издания
     */
    public Book(String title, String author, String isbn, int year) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.year = year;
    }

    // Геттеры
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public int getYear() { return year; }

    // Сеттеры (для редактирования)
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setYear(int year) { this.year = year; }

    @Override
    public String toString() {
        return String.format("Название: %s | Автор: %s | ISBN: %s | Год: %d",
                title, author, isbn, year);
    }

    /**
     * Проверяет, соответствует ли книга заданным критериям поиска.
     * Пустые или null-значения игнорируются.
     */
    public boolean matches(String title, String author, String isbn, Integer year) {
        if (title != null && !title.isEmpty() &&
                !this.title.toLowerCase().contains(title.toLowerCase())) {
            return false;
        }
        if (author != null && !author.isEmpty() &&
                !this.author.toLowerCase().contains(author.toLowerCase())) {
            return false;
        }
        if (isbn != null && !isbn.isEmpty() && !this.isbn.equals(isbn)) {
            return false;
        }
        if (year != null && this.year != year) {
            return false;
        }
        return true;
    }
}