package library;

public class Member {
    private String name;
    private int memberId;
    private int borrowedBooks;
    private boolean active;

    public Member() {
        this.name = "Unknown";
        this.memberId = 0;
        this.borrowedBooks = 0;
        this.active = true;
    }
    public Member(String name, int memberId, int borrowedBooks, boolean active) {
        this.name = name;
        this.memberId = memberId;
        this.borrowedBooks = borrowedBooks;
        this.active = active;
    }

    //Getters
    public String getName() {
        return name;
    }
    public int getMemberId() {
        return memberId;
    }
    public int getBorrowedBooks() {
        return borrowedBooks;
    }
    public boolean isActive() {
        return active;
    }

    //Setters
    public void setName(String name) {
        this.name = name;
    }
    public void setMemberId(int memberId) {
        if(memberId > 0){
            this.memberId = memberId;
        } else{
            System.out.println("Invalid id");
        }
    }
    public void setBorrowedBooks(int borrowedBooks) {
        if (borrowedBooks >= 0) {
            this.borrowedBooks = borrowedBooks;
        } else {
            System.out.println("Invalid number of books");
        }
    }
    public void setActive(boolean active) {
        this.active = active;
    }

    //Methods
    public String getMemberInfo() {
        return "Name: " + name + ", ID: " + memberId + ", Borrowed books: " + borrowedBooks + ", Active: " + active;
    }
    public void borrowBook() {
        if (active) {
            borrowedBooks++;
            System.out.println(name + " borrowed a book.");
        } else {
            System.out.println("Member is not active!");
        }
    }
    public void returnBook() {
        if (borrowedBooks > 0) {
            borrowedBooks--;
            System.out.println(name + " returned a book.");
        } else {
            System.out.println("No books to return!");
        }
    }

}
