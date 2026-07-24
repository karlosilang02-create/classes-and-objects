import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//class representing a Book
class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }
}

//class representing the library system
class Library {
    private List<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    // Check if a book already exists by title
    public boolean exists(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title.trim())) {
                return true;
            }
        }
        return false;
    }

    //add book to the library
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    //display all books in a formatted table
    public void displayBooks() {
        System.out.println("Book List:");
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        //output column headers formatted nicely
        System.out.printf("%-25s %-15s %-5s%n", "Title", "Author", "Year");
        for (Book book : books) {
            System.out.printf("%-25s %-15s %-5d%n", book.getTitle(), book.getAuthor(), book.getYear());
        }
    }

    //search for a book by title
    public void searchBook(String title) {
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title.trim())) {
                System.out.println("Book found!");
                System.out.println("Title: " + book.getTitle());
                System.out.println("Author: " + book.getAuthor());
                System.out.println("Year: " + book.getYear());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }
}

//main program
public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Library library = new Library();
        boolean running = true;

        while (running) {
            System.out.println("\nMenu");
            System.out.println("1 - Add Book");
            System.out.println("2 - Display Book");
            System.out.println("3 - Search Book");
            System.out.println("4 - Exit");

            int choice = readValidInt("", 1, 4);

            switch (choice) {
                case 1:
                    //validate Title
                    String title;
                    while (true) {
                        title = readNonEmptyString("Enter title: ");
                        if (library.exists(title)) {
                            System.out.println("Error: A book with this title already exists.");
                        } else {
                            break;
                        }
                    }

                    //validate Author
                    String author = readValidAuthor("Enter author: ");

                    //validate Year (1000 up to current year)
                    int currentYear = Year.now().getValue();
                    int year = readValidInt("Enter year: ", 1000, currentYear);

                    //add Book
                    Book book = new Book(title, author, year);
                    library.addBook(book);
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    String searchTitle = readNonEmptyString("Enter a book to search: ");
                    library.searchBook(searchTitle);
                    break;

                case 4:
                    running = false;
                    break;
            }
        }

        scanner.close();
    }

    //prevent empty or whitespace-only strings
    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Error: Input cannot be empty.");
        }
    }

    //make sure author contains only valid name characters
    private static String readValidAuthor(String prompt) {
        while (true) {
            String author = readNonEmptyString(prompt);
            if (author.matches("^[a-zA-Z\\s.\\-']+$")) {
                return author;
            }
            System.out.println("Error: Author name can only contain letters, spaces, dots, or hyphens.");
        }
    }

    //ensure valid integer within range and handle invalid types
    private static int readValidInt(String prompt, int min, int max) {
        while (true) {
            if (!prompt.isEmpty()) {
                System.out.print(prompt);
            }
            String input = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.println("Error: Please enter a number between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number input.");
            }
        }
    }
}