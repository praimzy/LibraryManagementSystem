package library;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //OBJECTS
        Book book1 = new Book("Harry Potter", "J.K. Rowling", 1997, true);
        Book book2 = new Book("Abai Zholy", "Mukhtar Auezov", 1942, true);
        Book book3 = new Book();

        Member member1 = new Member("Alema", 101, 0, true);
        Member member2 = new Member();

        Library library1 = new Library("AITU Library", "Astana", 500, 150000.0);
        Library library2 = new Library();

        //INFO TEST
        System.out.println("\n ***BOOK INFORMATION");
        System.out.println(book1.getBookInfo());

        System.out.println("\n*** MEMBER INFORMATION");
        System.out.println(member1.getMemberInfo());

        System.out.println("\n*** LIBRARY INFORMATION");
        System.out.println(library1.getLibraryInfo());

        //BOOK CLASS TEST
        System.out.println("\n*** BOOK METHODS");

        book1.borrowBook();
        System.out.println(book1.getBookInfo());

        book1.returnBook();
        System.out.println(book1.getBookInfo());

        book1.setYear(1945);
        System.out.println("Updated year: " + book1.getYear());

        //MEMBER CLASS TEST
        System.out.println("\n*** MEMBER METHODS");

        member1.borrowBook();
        member1.borrowBook();

        System.out.println(member1.getMemberInfo());

        member1.returnBook();
        System.out.println(member1.getMemberInfo());

        member1.setName("Aruzhan");
        System.out.println("Updated name: " + member1.getName());

        //LIBRARY CLASS TEST
        System.out.println("\n*** LIBRARY METHODS");

        library1.addBooks(50);
        System.out.println(library1.getLibraryInfo());

        library1.setBudget(200000.0);
        System.out.println("Updated budget: " + library1.getBudget());

        library1.setAddress("Astana, Kazakhstan");
        System.out.println("Updated address: " + library1.getAddress());

        //INPUT INFO FROM KEYBOARD
        System.out.println("\n*** CREATE A NEW MEMBER");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter member name: ");
        String name = scanner.nextLine();

        System.out.print("Enter member ID: ");
        int memberId = scanner.nextInt();

        Member member3 = new Member(name, memberId, 0, true);

        System.out.println(member3.getMemberInfo());

        // ARRAY/LIST OF BOOKS
        System.out.println("\n*** BOOK COLLECTION");

        Book[] books = {book1, book2, book3};

        for (int i = 0; i < books.length; i++) {
            System.out.println(books[i].getBookInfo());
        }

        System.out.println("\n*** STATIC METHOD");

        Library.displayLibraryCount();

        scanner.close();
    }
}
