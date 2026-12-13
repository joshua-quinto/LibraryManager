package com.library.model;

public class Magazine extends LibraryItem implements Borrowable{
    private int issueNumber;
    private boolean borrowed;
    private String borrower;

    public Magazine(String idNumber, String title, int year, int issueNumber){
        super(idNumber, title, year);
        setIssueNumber(issueNumber);
        this.borrowed = false;
        this.borrower = null;
    }
    public int getIssueNumber(){
        return this.issueNumber;
    }
    public void setIssueNumber(int issueNumber){
        if(issueNumber <= 0){
            throw new IllegalArgumentException("Issue number must be positive.");
        }
        this.issueNumber = issueNumber;
    }
    public String getBorrower(){
        return this.borrower;
    }

    @Override
    public boolean isBorrowed() {
        return this.borrowed;
    }

    @Override
    public String getDetails() {
        String status = borrowed ? "Borrowed by " + borrower : "Available";
        return "ID: " + getIdNumber() + ", " +
                "Title: " + getTitle() + ", " +
                "Issue: " + issueNumber + ", " +
                "Year: " + getYear() + ", " +
                "Status: " + status;
    }

    @Override
    public void borrowItem(String borrowerName) {
        if(borrowed){
            throw new IllegalArgumentException("Magazine is already borrowed by " + borrower + ".");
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
            throw new IllegalArgumentException("Magazine is currently not borrowed.");
        }
        this.borrowed = false;
        this.borrower = null;
    }

    @Override
    public String toString() {
        return getDetails();
    }
}
