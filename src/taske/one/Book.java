
package taske.one;

public class Book {
    private String title;
    private String author;
    private int Isbn;
    private boolean isAvailable;

    public Book(String title, String author, int Isbn) {
        this.title = title;
        this.author = author;
        this.Isbn = Isbn;
        this.isAvailable=true;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getIsbn() {
        return Isbn;
    }

    public void setIsbn(int Isbn) {
        this.Isbn = Isbn;
    }

    public boolean isIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    @Override
    public String toString() {
        return "Book{" + "title=" + title + ", author=" + author + ", Isbn=" + Isbn + ", isAvailable=" + isAvailable + '}';
    }

    
        public void BookInfo(){
       System.out.println( "title=" + title + ", author=" + author + ", Isbn=" + Isbn );
               if( isAvailable) 
           System.out.println("Available:"+"Yes"); 
               else
            System.out.println("Available:"+"No");
    }

    void returnBook(Book b2) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    void showBorrowedBooks() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
        
}

    
   

   
   
    



