public class Main {
//Main Method
    public static void main(String[] args) {
        // Creates a new library
        Library library = new Library();

        // Loads books from the file
        library.loadBooks("librarybooks.txt");

        // Gets all books from the library
        java.util.List<Book> books = library.getAllBooks();

        // Displays the number of books
        System.out.println("Total Books: " + books.size());

        // Displays information about each book
        System.out.println("\nAll Books:");
        for (Book book : books) {
            System.out.println("ID: " + book.getId());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Keywords: " + book.getKeywords());
        }

//Testing Methods
        // Tests searching for a book by ID
        if (books.size() > 0) {
            Book firstBook = books.get(0);
            System.out.println("\nSearch By ID:");
            Book foundBook = library.getBookById(firstBook.getId());
            if (foundBook != null) {
                System.out.println(foundBook.getTitle());
            }

            // Tests searching by author
            System.out.println("\nSearch By Author:");
            System.out.println(library.getAllBooksByAuthor(firstBook.getAuthor()).size());

            // Tests searching by keyword
            if (firstBook.getKeywords().size() > 0) {
                String keyword = firstBook.getKeywords().get(0);
                System.out.println("\nSearch By Keyword:");
                System.out.println(library.getAllBooksWithKeyword(keyword).size());
            }

            // Tests searching by title
            System.out.println("\nSearch By Title:");
            System.out.println(library.getAllBooksWithTitleLike(firstBook.getTitle()).size());

            // Displays all unique keywords
            System.out.println("\nAll Keywords:");
            System.out.println(library.getAllKeywords());

            // Tests removing a book
            System.out.println("\nRemove Book:");
            library.removeBook(firstBook);
            System.out.println("Books Remaining: " + library.getAllBooks().size());
        }
    }
}
