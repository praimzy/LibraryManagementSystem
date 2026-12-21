package library;

public class Book {
    private String title;
    private String author;
    private int year;
    private boolean available;


    public Book() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.year = 0;
        this.available = true;
    }

    public Book(String title, String author, int year, boolean available) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = available;
    }

    //Getters
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public int getYear() {
        return year;
    }
    public boolean isAvailable() {
        return available;
    }
     //Setters
    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    public void setYear(int year) {
        if (year>0){
            this.year = year;
        } else {
            System.out.println("Invalid year");
        }
    }

    //Methods
    public String getBookInfo(){
        return "Title: "+title+", Author: "+author+", Year: "+year+", Available: "+available;
    }
    public void borrowBook(){
        if(available){
            available=false;
            System.out.println(title+" has been borrowed");
        } else {
            System.out.println(title+" is not available");
        }
    }
    public void returnBook(){
        if(!available){
            available = true;
            System.out.println(title+" has been returned");
        }else{
            System.out.println(title+" wasn't borrowed");
        }
    }


}
