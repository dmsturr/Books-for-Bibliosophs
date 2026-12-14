// Author's Caden Buckley and Dylan Sturr
//12/13/2026
//email: buckley@mtu.edu, dmsturr@mtu.edu
public class Book {
//Variables 
    // Stores the book title as text
    private String title;
    // Stores author's name as text
    private String author;
    //Stores the book's ID as number
    private int id;
    //Stores a list of keywords describing books
    private java.util.List<String> keywords;
    // Creates a book with default empty values
//First Constructor
    public Book() {
        this("", "", 0, new java.util.ArrayList<String>());
    }
//Second Constructor 
    // Creates a book using the information we are given
    // Four pieces of info are needed when creating a book. 
    public Book(String title, String author, int id, 
    java.util.List<String> keywords) 
    {   //gets the information provided and stores it in the vaiables. 
        this.title = title;
        this.author = author;
        this.id = id;
        this.keywords  = new java.util.ArrayList<String>(keywords);
    }
//Getters
    // Returns the book's title
    public String getTitle() {
        return title;
    }

    // Returns the author's name
    public String getAuthor() {
        return author;
    }

    // Returns the book's ID
    public int getId() {
        return id;
    }

    // Returns the book's keywords
    public java.util.List<String> getKeywords() {
        return new java.util.ArrayList<String>(keywords);
    }
//Setters
    // Setting the Book
    // Setting the title 
    public void setTitle(String title) {
        this.title = title;
    }
    //Setting the name
    public void setAuthor(String author){
        this.author = author;
    }
    //Setting the ID
    public void setId(int id) {
        this.id = id;
    }
    // Setting the keywords
    public void setKeywords(java.util.List<String> keywords) 
    {this.keywords = new java.util.ArrayList<String>(keywords);
    }
}
