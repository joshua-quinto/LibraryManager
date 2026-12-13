package com.library.ui;
import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {
    private final Library library;
    private final DefaultTableModel tableModel;
    private final JTable itemTable;
    private final JComboBox<String> typeCombo;
    private final JTextField idField;
    private final JTextField titleField;
    private final JTextField yearField;
    private final JTextField extraField;
    private final JTextField searchField;

    public MainFrame() {
        this.library = new Library();

        setTitle("Library Manager");
        setSize(850, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel northPanel = new JPanel(new BorderLayout(5, 5));
        northPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JPanel formPanel = new JPanel(new GridLayout(2, 5, 8, 6));
        typeCombo = new JComboBox<>(new String[]{"Book", "Magazine"});
        idField = new JTextField();
        titleField = new JTextField();
        yearField = new JTextField();
        extraField = new JTextField();

        formPanel.add(new JLabel("Type:"));
        formPanel.add(new JLabel("ID:"));
        formPanel.add(new JLabel("Title:"));
        formPanel.add(new JLabel("Year:"));
        formPanel.add(new JLabel("Author / Issue #:"));

        formPanel.add(typeCombo);
        formPanel.add(idField);
        formPanel.add(titleField);
        formPanel.add(yearField);
        formPanel.add(extraField);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");
        searchPanel.add(new JLabel("Search (ID/Title):"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        northPanel.add(formPanel, BorderLayout.CENTER);
        northPanel.add(searchPanel, BorderLayout.SOUTH);
        add(northPanel, BorderLayout.NORTH);

        String[] columns = {"Type", "ID", "Title", "Year", "Author / Issue", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        itemTable = new JTable(tableModel);
        itemTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(itemTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton addButton = new JButton("Add Item");
        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");
        JButton deleteButton = new JButton("Delete");

        buttonPanel.add(addButton);
        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(deleteButton);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> handleAdd());
        borrowButton.addActionListener(e -> handleBorrow());
        returnButton.addActionListener(e -> handleReturn());
        deleteButton.addActionListener(e -> handleDelete());
        searchButton.addActionListener(e -> refreshTable(library.search(searchField.getText())));
        showAllButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable(library.getAll());
        });

        refreshTable(library.getAll());
    }

    private void handleAdd() {
        try {
            String type = (String) typeCombo.getSelectedItem();
            String id = idField.getText();
            String title = titleField.getText();
            int year = Integer.parseInt(yearField.getText());
            String extra = extraField.getText();

            if ("Book".equals(type)) {
                library.add(new Book(id, title, year, extra, false, null));
            } else {
                int issueNumber = Integer.parseInt(extra);
                library.add(new Magazine(id, title, year, issueNumber));
            }

            clearForm();
            refreshTable(library.getAll());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year and Issue Number must be valid integers.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleBorrow() {
        int row = itemTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an item to borrow first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String id = (String) tableModel.getValueAt(row, 1);
        String borrower = JOptionPane.showInputDialog(this, "Enter borrower name:");
        if (borrower == null) {
            return;
        }
        try {
            library.borrowItem(id, borrower);
            refreshTable(library.getAll());
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Borrow Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleReturn() {
        int row = itemTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an item to return first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String id = (String) tableModel.getValueAt(row, 1);
        try {
            library.returnItem(id);
            refreshTable(library.getAll());
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Return Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDelete() {
        int row = itemTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an item to delete first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String id = (String) tableModel.getValueAt(row, 1);
        library.remove(id);
        refreshTable(library.getAll());
    }

    private void refreshTable(List<LibraryItem> items) {
        tableModel.setRowCount(0);
        for (LibraryItem item : items) {
            String type = (item instanceof Book) ? "Book" : "Magazine";
            String extra = (item instanceof Book book)
                    ? book.getAuthor()
                    : "Issue #" + ((Magazine) item).getIssueNumber();
            String status = (item instanceof Book book)
                    ? (book.isBorrowed() ? "Borrowed by " + book.getBorrower() : "Available")
                    : (((Magazine) item).isBorrowed() ? "Borrowed by " + ((Magazine) item).getBorrower() : "Available");

            tableModel.addRow(new Object[]{
                    type,
                    item.getIdNumber(),
                    item.getTitle(),
                    item.getYear(),
                    extra,
                    status
            });
        }
    }

    private void clearForm() {
        idField.setText("");
        titleField.setText("");
        yearField.setText("");
        extraField.setText("");
    }

    private void handleEdit() {
        int row = itemTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a row to edit first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String targetId = (String) tableModel.getValueAt(row, 1);
        try {
            String type = (String) typeCombo.getSelectedItem();
            String newId = idField.getText();
            String title = titleField.getText();
            int year = Integer.parseInt(yearField.getText());
            String extra = extraField.getText();

            LibraryItem updated = "Book".equals(type)
                    ? new Book(newId, title, year, extra, false, null)
                    : new Magazine(newId, title, year, Integer.parseInt(extra));

            if (!library.update(targetId, updated)) {
                JOptionPane.showMessageDialog(this, "Could not update item.", "Update Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            clearForm();
            refreshTable(library.getAll());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year and Issue Number must be valid integers.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}