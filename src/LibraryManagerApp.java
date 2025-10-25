import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Главное консольное приложение менеджера библиотеки.
 */
public class LibraryManagerApp {
    private static final Library library = new Library();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Добро пожаловать в Менеджер Библиотеки!");
        try {
            BookFileHandler.loadLibrary(library);
        } catch (IOException e) {
            System.err.println("Ошибка при загрузке данных: " + e.getMessage());
        }

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addBook();
                case "2" -> editBook();
                case "3" -> deleteBook();
                case "4" -> listBooks();
                case "5" -> searchBooks();
                case "6" -> saveToFile();
                case "7" -> loadFromFile();
                case "0" -> {
                    System.out.println("До свидания!");
                    running = false;
                }
                default -> System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
            System.out.println("\n=== Меню ===");
            System.out.println("1. Добавить книгу");
            System.out.println("2. Редактировать книгу");
            System.out.println("3. Удалить книгу");
            System.out.println("4. Вывести список книг");
            System.out.println("5. Найти книгу");
            System.out.println("6. Сохранить в файл");
            System.out.println("7. Загрузить из файла");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

    }

    private static void addBook() {
        System.out.print("Введите название: ");
        String title = scanner.nextLine();
        System.out.print("Введите автора: ");
        String author = scanner.nextLine();
        System.out.print("Введите ISBN: ");
        String isbn = scanner.nextLine();

        // Проверка уникальности ISBN
        if (library.findBookByIsbn(isbn) != null) {
            System.out.println("❌ Ошибка: Книга с ISBN '" + isbn + "' уже существует!");
            return;
        }

        System.out.print("Введите год издания: ");
        String yearStr = scanner.nextLine();


        // Проверка года
        try {
            int year = Integer.parseInt(yearStr);
            if (year < 0 || year > 2025) {
                System.out.println("Год должен быть в диапазоне 0–2025.");
                return;
            }
            library.addBook(new Book(title, author, isbn, year));
            System.out.println("✅ Книга успешно добавлена!");
        } catch (NumberFormatException e) {
            System.out.println("❌ Ошибка: введён некорректный год.");
        }
    }


    private static void deleteBook() {
        System.out.print("Введите ISBN книги для удаления: ");
        String isbn = scanner.nextLine();
        if (library.removeBook(isbn)) {
            System.out.println("Книга успешно удалена.");
        } else {
            System.out.println("Книга с таким ISBN не найдена.");
        }
    }


    private static void editBook() {
        System.out.print("Введите ISBN книги для редактирования: ");
        String isbn = scanner.nextLine();
        Book book = library.findBookByIsbn(isbn);
        if (book == null) {
            System.out.println("Книга с таким ISBN не найдена.");
            return;
        }

        System.out.println("Текущие данные: " + book);
        System.out.print("Новое название (оставьте пустым, чтобы не менять): ");
        String title = scanner.nextLine();
        if (!title.isEmpty()) book.setTitle(title);

        System.out.print("Новый автор: ");
        String author = scanner.nextLine();
        if (!author.isEmpty()) book.setAuthor(author);

        System.out.print("Новый ISBN: ");
        String newIsbn = scanner.nextLine();
        if (!newIsbn.isEmpty()) book.setIsbn(newIsbn);

        System.out.print("Новый год: ");
        String yearStr = scanner.nextLine();
        if (!yearStr.isEmpty()) {
            try {
                int year = Integer.parseInt(yearStr);
                if (year >= 0 && year <= 2025) {
                    book.setYear(year);
                } else {
                    System.out.println("Год вне допустимого диапазона. Не изменён.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Некорректный год. Не изменён.");
            }
        }
        System.out.println("Книга обновлена.");
    }

    private static void listBooks() {
        List<Book> books = library.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("Библиотека пуста.");
            return;
        }
        System.out.println("\n--- Список книг ---");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }

    private static void searchBooks() {
        System.out.print("Название (можно частично): ");
        String title = scanner.nextLine();
        System.out.print("Автор (можно частично): ");
        String author = scanner.nextLine();
        System.out.print("ISBN (точное совпадение): ");
        String isbn = scanner.nextLine();
        System.out.print("Год (точное значение, оставить пустым — любой): ");
        String yearStr = scanner.nextLine();

        Integer year = null;
        if (!yearStr.isEmpty()) {
            try {
                year = Integer.parseInt(yearStr);
            } catch (NumberFormatException e) {
                System.out.println("Некорректный год. Будет проигнорирован.");
            }
        }

        List<Book> results = library.searchBooks(
                title.isEmpty() ? null : title,
                author.isEmpty() ? null : author,
                isbn.isEmpty() ? null : isbn,
                year
        );

        if (results.isEmpty()) {
            System.out.println("Книги по вашему запросу не найдены.");
        } else {
            System.out.println("\n--- Результаты поиска ---");
            for (Book book : results) {
                System.out.println(book);
            }
        }
    }

    private static void saveToFile() {
        try {
            BookFileHandler.saveLibrary(library);
            System.out.println("Данные успешно сохранены в файл " + BookFileHandler.FILENAME);
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении: " + e.getMessage());
        }
    }

    private static void loadFromFile() {
        try {
            BookFileHandler.loadLibrary(library);
            System.out.println("Данные успешно загружены из файла " + BookFileHandler.FILENAME);
        } catch (IOException e) {
            System.err.println("Ошибка при загрузке: " + e.getMessage());
        }
    }
}