package model;

public class Book {
    private String title;
    private String author;
    private double price;
    private String imagePath;

    public Book(String title, String author, double price, String imagePath) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.imagePath = imagePath;
    }

    // Getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }
    public String getImagePath() { return imagePath; }
}
