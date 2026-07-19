class Book{
    int bookId;
    String title;
    String author;
    double price;
    static String libraryName;
    static int bookCount;

    Book(int id,String t,String a,double p){
        bookId=id;
        title=t;
        author=a;
        price=p;
        bookCount++;

    }

    void displayBook(){
        System.out.println("Book Id :"+bookId);
        System.out.println("Title of the book :"+title);
        System.out.println("Author of the book :"+author);
        System.out.println("Price of the book  is :"+price);
        System.out.println();
    }
    static void displayLibraryName(){
        System.out.println("Libraray Name is :"+libraryName);

    }
    static void displayBookCount(){
         System.out.println("Libraray's book count is :"+bookCount);

    }





}
public class Ass2 {

    public static void main(String[] args) {

        Book.libraryName = "City Central Library";

        Book b1 = new Book(101, "Java", "abc", 650);
        Book b2 = new Book(102, "Python", "pqr", 799);
        Book b3 = new Book(103, "C++", "xyz", 899);

        Book.displayLibraryName();
        System.out.println();


        
        b1.displayBook();
        b2.displayBook();
        b3.displayBook();

        Book.displayBookCount();
    }
}