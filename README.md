# LibraryManager

A Java Swing desktop application for managing a library collection of books and magazines using object-oriented programming principles and an `ArrayList`-backed service layer.

## Features

- **Add & Edit Items:** Add or update `Book` (author) and `Magazine` (issue number) entries with input validation and duplicate-ID checks.
- **Borrow & Return:** Borrow or return items through the `Borrowable` interface and collect borrower details using `JOptionPane`.
- **Search & Clear:** Filter items by ID or title and clear the filter to restore the full list.
- **Delete with Confirmation:** Remove selected items only after confirming via `JOptionPane.showConfirmDialog`.
- **Row-Click Autofill:** Clicking a row in the `JTable` loads its fields into the form for easy editing.

## Project Structure

```text
LibraryManager/
├── src/com/library/
│   ├── Main.java
│   ├── model/
│   │   ├── LibraryItem.java
│   │   ├── Borrowable.java
│   │   ├── Book.java
│   │   └── Magazine.java
│   ├── service/
│   │   └── Library.java
│   └── ui/
│       └── MainFrame.java
├── docs/
│   ├── uml.png
│   └── screenshot.png
├── .gitignore
└── README.md