/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package taske.one;

import java.util.ArrayList;
import java.util.List;
public class User {
    private int userId;
    private String Name;
    List<Book> borrowedBooks;

    public User(int userId, String Name) {
        this.userId = userId;
        this.Name = Name;
        this.borrowedBooks=new ArrayList<>();
    }
    
    
     public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
    
    public void borrowedBook(Book book){
        if(book.isIsAvailable()){ 
             borrowedBooks.add(book);
        System.out.println("the Book Is Borrowed:"+book.getTitle());
      }else{
         System.out.println("Book Is Not Available!");
    }
    }
     public void returnBook(String Book){
             for(int i=0;i<borrowedBooks.size();i++){
         Book book=borrowedBooks.get(i);
         if(borrowedBooks.contains(i)){
             book.setIsAvailable(true);
             borrowedBooks.remove(i);
             System.out.println("The Book Is Returnd:"+book.getTitle());
         }
     }
     System.out.println("The Book Isn't Found!"); 
 }
       
     public void showBook(){
          if(borrowedBooks.isEmpty()){ 
         System.out.println("You Haven't Borrowed Any Books");
 }else{
            System.out.println("Your Borrowed Books:");
            for(int i=0; i<borrowedBooks.size();i++){
                 Book book=borrowedBooks.get(i);
            book.BookInfo();          
       }
     }  
   }

    @Override
    public String toString() {
        return "User{" + "userId=" + userId + ", Name=" + Name + ", borrowedBooks=" + borrowedBooks + '}';
    }

    void add(User user) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

   
    
}
