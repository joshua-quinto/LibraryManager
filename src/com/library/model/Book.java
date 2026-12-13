package com.library.model;

public class Book extends LibraryItem implements Borrowable{
    private String author;
    private boolean borrowed;
    private String borrower;


    public Book(String idNumber, String title, int year, String author, boolean borrowed, String borrower){
        super(idNumber,title, year);
        setAuthor(author);
        if(borrowed){
            if(borrower == null || borrower.isEmpty()){
                throw new IllegalArgumentException("Borrower name cannot be empty.");
            }
            this.borrowed = true;
            this.borrower = borrower;
        }else{
            this.borrowed = false;
            this.borrower = null;
        }
    }
    public String getAuthor(){
        return this.author;
    }

    public void setAuthor(String author){
        if(author == null || author.isEmpty()){
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author;
    }
    public boolean isBorrowed(){
        return this.borrowed;
    }
    public String getBorrower(){
        return this.borrower;
    }

    @Override
    public String getDetails() {
        String status = borrowed ? "Borrowed by " + borrower : "Available";
        return "ID: " + getIdNumber() + ", " +
                "Title: " + getTitle() + ", " +
                "Author: " + getAuthor() + ", " +
                "Year: " + getYear() + ", " +
                "Status: " + status;
    }

    @Override
    public void borrowItem(String borrowerName) {
        if(borrowed){
            throw new IllegalArgumentException("Book is already borrowed by " + borrower + ".");
        }
        if(borrowerName == null || borrowerName.isEmpty()){
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        this.borrower = borrowerName;
        this.borrowed = true;
    }

    @Override
    public void returnItem() {
        if(!borrowed){
            throw new IllegalArgumentException("Book is currently not borrowed.");
        }
        this.borrowed = false;
        this.borrower = null;
    }

    @Override
    public String toString() {
        return getDetails();
    }
}
