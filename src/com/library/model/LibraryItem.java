package com.library.model;

public abstract class LibraryItem {
    private String idNumber;
    private String title;
    private int year;

    public LibraryItem(String idNumber, String title, int year){
        setIdNumber(idNumber);
        setTitle(title);
        setYear(year);
    }

    public String getIdNumber(){
        return idNumber;
    }

    public void setIdNumber(String idNumber){
        if(idNumber == null || idNumber.isEmpty()){
            throw new IllegalArgumentException("ID number cannot be empty.");
        }
        this.idNumber = idNumber;
    }

    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
        if(title == null || title.isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title;
    }

    public int getYear(){
        return year;
    }

    public void setYear(int year){
        if(year < 1000 || year > 2100){
            throw new IllegalArgumentException("Year must be between 1000 and 2100.");
        }
        this.year = year;
    }

    public abstract String getDetails();
}
