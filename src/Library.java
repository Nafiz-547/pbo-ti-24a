import java.util.ArrayList;
public class Library {
    private ArrayList<Book> books;
    
    public Library(){
        books = new ArrayList<>();
    }
    
    public void addbook(Book book) {
        books.add(book);
    }
    
    public void showLibrary(){
        System.out.println("Isi Library: ");
        for (Book book : books) {
            book.displayInfo();
        }
    }
}
