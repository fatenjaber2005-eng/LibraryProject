
package taske.one;

import java.util.List;
import java.util.ArrayList;

public class Library {
    List<User> users;
    List<Book> books;
    public Library() {
    books = new ArrayList<>();
    users = new ArrayList<>();
}


    public Library(List<User> users, List<Book> books) {
        this.users = users;
        this.books = books;
    }

   
 
    public void addNewBook(Book book){
        books.add(book);
          System.out.println("Book added: " + book.getTitle());  
    }
       public void removeBook(Book book){
       if(books.remove(book)){
            System.out.println("Book Removed: " + book.getTitle());   
        } else {
            System.out.println("Book Not Found!");
    }
}
        public void showBook(){
        if (books.isEmpty()) {
            System.out.println("No Book In Library!");
            return;
        }

        System.out.println("Available Books In Library:");
        for (Book book : books) {
            if (book.isIsAvailable()) {
                book.BookInfo();
            }
        }
    }    
           public Book findBook(String title){
             for (Book book : books){
                 if (book.getTitle().equalsIgnoreCase(title)) {
                     book.BookInfo();
                     return book;
                  }
             }
             return null;
           }
           public Book findBook(int Isbn){
             for (Book book : books){
                  if (book.getIsbn() == Isbn){
                       return book;
                  }
             }
           return null;
               
           }
           public void NewUser( User user){
             users.add(user);
              System.out.println("User Added" + user.getName());  
               
           }
}

   
    
