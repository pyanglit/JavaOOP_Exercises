package Book;

public class BookMain {
    public static void main(String[] args) {
       
        Book book1 = new Book("On the origin of Species", "Charles Darwin", "9780743273565");
        Book book2 = new Book("The greate gatsby", "F Scott Fitgerald", "9780060935467");
        Book book3 = new Book("The catcher in the rye", "J.D Salinger", "9780451524935");

      
        Book.addBook(book1);
        Book.addBook(book2);
        Book.addBook(book3);

        Book.displayAllBooks();


        Book.removeBook("9780060935467");

    
        Book.displayAllBooks();
    }
}