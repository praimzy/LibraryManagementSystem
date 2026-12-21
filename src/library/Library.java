package library;

public class Library {
    private String name;
    private String address;
    private int totalBooks;
    private double budget;

    private static int libraryCount = 0;

    public Library() {
        this.name = "Unknown";
        this.address = "Unknown";
        this.totalBooks = 0;
        this.budget = 0.0;
        libraryCount++;
    }
    public Library(String name, String address, int totalBooks, double budget) {
        this.name = name;
        this.address = address;
        this.totalBooks = totalBooks;
        this.budget = budget;
        libraryCount++;
    }

    //Getters
    public String getName() {
        return name;
    }
    public String getAddress() {
        return address;
    }
    public int getTotalBooks() {
        return totalBooks;
    }
    public double getBudget() {
        return budget;
    }

    //Setters
    public void setName(String name) {
        this.name = name;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setTotalBooks(int totalBooks) {
        if (totalBooks >= 0) {
            this.totalBooks = totalBooks;
        } else {
            System.out.println("Invalid number of books");
        }
    }
    public void setBudget(double budget) {
        if (budget >= 0) {
            this.budget = budget;
        } else {
            System.out.println("Invalid budget");
        }
    }

    //Methods
    public String getLibraryInfo() {
        return "Library: " + name + ", Address: " + address + ", Total books: " + totalBooks + ", Budget: " + budget;
    }
    public void addBooks(int amount) {
        if (amount > 0) {
            totalBooks += amount;
            System.out.println(amount + " books added");
        } else {
            System.out.println("Invalid amount");
        }
    }
    public static void displayLibraryCount() {
        System.out.println("Total libraries created: " + libraryCount);
    }
}
