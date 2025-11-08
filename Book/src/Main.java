public class Main {

     public static  void main (String[] args){

         BookPrinter printer = new BookPrinter();
         BookRepository repository=new BookRepository();

         Book book1= new Book("JAVA","A",200);
         repository.addbook(book1);

         Book book2= new Book("C++","B",500);
         repository.addbook(book2);


         for(Book b: repository.getBookList()){
             printer.print(b);
         }

     }

}
