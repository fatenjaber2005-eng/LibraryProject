
package taske.one;

import java.util.ArrayList;
import java.util.Scanner;

public class LibraryProject{

    private static int Isbn;
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        Library library = new Library();
        Book book1 = new Book("prog","Ahmed",123);
        Book book2 = new Book("eng","Faten",124);
        library.addNewBook(book1);
        library.addNewBook(book2);
        User user = new User(1,"Ahmed");
        library.NewUser(user);
        for (;;) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Show Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Show My Books");
            System.out.println("0. Exit");
            System.out.print("Choose An Option: ");

         int choice = sc.nextInt();
            sc.nextLine();
            
        
        
        
      switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();
                    library.addNewBook(new Book(title, author, Isbn));
                    break;

                case 2:
                    library.showBook();
                    break;

                case 3:
                System.out.print("Enter Book Title or ISBN to borrow: ");
                String search = sc.nextLine();
                Book foundBook = library.findBook(search);

                if (foundBook != null && foundBook.isIsAvailable()) {
                    user.borrowedBook(foundBook);
                    foundBook.setIsAvailable(false);
                    System.out.println("You borrowed: " + foundBook.getTitle());
                } else {
                    System.out.println("Book not found or not available.");
                }

                    break;

                case 4:
                    System.out.print("Enter User ID: ");
                    int uid2 = sc.nextInt();
                    sc.nextLine();
                    Book u2 = library.findBook(uid2);
                    if (u2 != null) {
                        System.out.print("Enter book title or ISBN: ");
                        String key2 = sc.nextLine();
                        Book b2 = library.findBook(key2);
                        if (b2 != null) u2.returnBook(b2);
                        else System.out.println("Book not found.");
                    } else {
                        System.out.println("User not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter User ID: ");
                    int uid3 = sc.nextInt(); sc.nextLine();
                    Book u3 = library.findBook(uid3);
                    if 
                            (u3 != null) u3.showBorrowedBooks();
                    else 
                        System.out.println("User not found.");
                    break;

                case 0:
                    System.out.println("Exiting");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

