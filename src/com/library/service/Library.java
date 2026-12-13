package com.library.service;

import com.library.model.Borrowable;
import com.library.model.LibraryItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Library {
    private final ArrayList<LibraryItem> items;

    public Library(){
        this.items = new ArrayList<>();
    }
    public void add(LibraryItem item){
        if(item == null){
            throw new IllegalArgumentException("Item cannot be null.");
        }
        if(findById(item.getIdNumber()) != null){
            throw new IllegalArgumentException("Item ID already exists: " + item.getIdNumber());
        }
        items.add(item);
    }
    public boolean remove(String idNumber){
        LibraryItem existing = findById(idNumber);
        if(existing == null){
            return false;
        }
        return items.remove(existing);
    }
    public boolean update(String idNumber, LibraryItem updatedItem){
        if(updatedItem == null){
            throw new IllegalArgumentException("Updated item cannot be null.");
        }
        for(int i = 0; i < items.size(); i++){
            if (items.get(i).getIdNumber().equalsIgnoreCase(idNumber)) {
                items.set(i, updatedItem);
                return true;
            }
        }
        return false;
    }
    public LibraryItem findById(String idNumber){
        if(idNumber == null || idNumber.isEmpty()){
            return null;
        }
        for(LibraryItem item : items){
            if(item.getIdNumber().equalsIgnoreCase(idNumber)){
                return item;
            }
        }
        return null;
    }
    public List<LibraryItem> getAll(){
        return Collections.unmodifiableList(items);
    }
    public List<LibraryItem> search(String keyword){
        if(keyword == null || keyword.isEmpty()){
            return getAll();
        }
        String query = keyword.toLowerCase();
        ArrayList<LibraryItem> matches = new ArrayList<>();
        for(LibraryItem item : items){
            if(item.getIdNumber().toLowerCase().contains(query) || item.getTitle().toLowerCase().contains(query)){
                matches.add(item);
            }
        }
        return matches;
    }
    public void borrowItem(String idNumber, String borrowerName){
        LibraryItem item = findById(idNumber);
        if(item == null){
            throw new IllegalArgumentException("Item not found " + idNumber);
        }
        if(item instanceof Borrowable borrowable){
            borrowable.borrowItem(borrowerName);
        }
    }
    public void returnItem(String idNumber){
        LibraryItem item = findById(idNumber);
        if(item == null){
            throw new IllegalArgumentException("Item not found " + idNumber);
        }
        if(item instanceof Borrowable borrowable){
            borrowable.returnItem();
        }
    }
}
