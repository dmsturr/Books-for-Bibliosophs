/**
 * The Library class. Handles storage and retrieval of books.
 *
 * @author Caden Buckley
 * @email cbuckley@mtu.edu
 * 
 * @author Dylan Sturr
 * @email dmsturr@mtu.edu
 *
 * @date 12/14/2026
 */
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Library {
//Variables
    // Stores a list of all books in the library
    private List<Book> books;
//First Constructor
    // Creates an empty library
    public Library() {
        books = new ArrayList<Book>();
    }
//Second Constructor
    // Creates a library using a list of books we are given
    public Library(List<Book> books) {
        this.books = new ArrayList<Book>(books);
    }
//Load Books
    // Reads book information from a file
    public void loadBooks(String filename) {
        try (Scanner input = new Scanner(new File(filename))) {
            // Reads the total number of books in the file
            int bookCount = input.nextInt();
            input.nextLine();
            // Goes through each book in the file
            for (int i = 0; i < bookCount; i++) {
                // Reads the book's ID, title, and author
                int bookId = Integer.parseInt(input.nextLine().trim());
                String bookTitle = input.nextLine().trim();
                String bookAuthor = input.nextLine().trim();
                // Separates the keywords into individual words
                String[] keywordParts = input.nextLine().split(",");
                // Creates a list to store the keywords
                List<String> keywordList = new ArrayList<String>();
                // Adds each keyword to the list
                for (String keyword : keywordParts) {
                    keywordList.add(keyword.trim());
                }
                // Creates a new book and adds it to the library
                Book newBook = new Book(bookTitle, bookAuthor, bookId, keywordList);
                books.add(newBook);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File could not be found.");
        }
    }
//Get All Books
    // Returns a copy of all books in the library
    public List<Book> getAllBooks() {
        return new ArrayList<Book>(books);
    }
//Remove Book
    // Removes a book from the library
    public void removeBook(Book book) {
        books.remove(book);
    }
//Get Book By ID
    // Finds a book using its ID
    public Book getBookById(int id) {
        // Checks each book in the library
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        // Returns null if the book cannot be found
        return null;
    }
//Get All Keywords
    // Returns a list of all unique keywords
    public List<String> getAllKeywords() {
        // Creates a list to store the keywords
        List<String> allKeywords = new ArrayList<String>();
        // Goes through every book in the library
        for (Book book : books) {
            // Checks each keyword belonging to the book
            for (String keyword : book.getKeywords()) {
                boolean keywordExists = false;
                // Checks if the keyword is already in the list
                for (String existingKeyword : allKeywords) {
                    if (existingKeyword.equalsIgnoreCase(keyword)) {
                        keywordExists = true;
                        break;
                    }
                }
                // Adds the keyword if it is not already there
                if (!keywordExists) {
                    allKeywords.add(keyword);
                }
            }
        }
        return allKeywords;
    }
//Get All Books By Author
    // Finds books written by a specific author
    public List<Book> getAllBooksByAuthor(String author) {
        // Creates a list to store matching books
        List<Book> matchingBooks = new ArrayList<Book>();
        // Checks every book in the library
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                matchingBooks.add(book);
            }
        }
        return matchingBooks;
    }
//Get All Books With Keyword
    // Finds books that contain a specific keyword
    public List<Book> getAllBooksWithKeyword(String keyword) {
        // Creates a list to store matching books
        List<Book> matchingBooks = new ArrayList<Book>();
        // Checks every book in the library
        for (Book book : books) {
            // Checks every keyword belonging to the book
            for (String bookKeyword : book.getKeywords()) {
                if (bookKeyword.equalsIgnoreCase(keyword)) {
                    matchingBooks.add(book);
                    break;
                }
            }
        }
        return matchingBooks;
    }
//Get All Books With Title Like
    // Finds books that contain the search text in their title
    public List<Book> getAllBooksWithTitleLike(String searchText) {
        // Creates a list to store matching books
        List<Book> matchingBooks = new ArrayList<Book>();
        // Checks every book in the library
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(searchText.toLowerCase())) {
                matchingBooks.add(book);
            }
        }
        return matchingBooks;
    }
}