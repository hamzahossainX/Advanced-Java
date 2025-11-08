import java.util.ArrayList;
import java.util.List;

public class BookRepository {

     private List<Book> bookList = new ArrayList<>();

     public  void addbook(Book book)
     {
         bookList.add(book);
         System.out.println("Book added ");

     }

     public List<Book> getBookList(){
         return bookList;
     }





}
