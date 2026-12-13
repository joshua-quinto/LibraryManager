package com.library.model;

public interface Borrowable {
    void borrowItem(String borrowerName);
    void returnItem();
    boolean isBorrowed();
}
