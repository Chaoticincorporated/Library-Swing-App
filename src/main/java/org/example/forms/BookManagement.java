package org.example.forms;

import org.example.Models.Book;
import org.example.Services.LibraryDB;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Optional;
import java.util.Scanner;

/*
 * Maxwell Schriner
 */
public class BookManagement extends BaseFrame{
    private JPanel bookManagementPnl;
    private JButton returnBtn;
    private JTable bookTbl;
    private JButton addBookBtn;
    private JButton deleteBookBtn;
    private JButton editBookBtn;
    private JButton submitBtn;
    private JTextField titleTxf;
    private JTextField authorTxf;
    private JTextField copiesTxf;
    private JTextField idTxf;

    private LibraryDB library = LibraryDB.getInstance();
    private DefaultTableModel model;

    private String currentAction;

    public BookManagement(){
        super(500,500);
        setContent(bookManagementPnl);

        String[] columnHeaders = {"Id", "Title", "Author", "Copies"};
        model = new DefaultTableModel(columnHeaders, 0);
        setRows(library);

        bookTbl.setModel(model);

        returnBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new MainMenu();
                dispose();
            }
        });
        addBookBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentAction = "addBook";
                titleTxf.setEnabled(true);
                authorTxf.setEnabled(true);
                copiesTxf.setEnabled(true);
                submitBtn.setEnabled(true);
            }
        });
        deleteBookBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentAction = "deleteBook";
                idTxf.setEnabled(true);
                submitBtn.setEnabled(true);
            }
        });
        editBookBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentAction = "editBook";
                if (idTxf.getText().isEmpty()) {
                    editBookBtn.setText("Get Book Details");
                    idTxf.setEnabled(true);
                } else {
                    Optional<Book> bookToEdit = library.books.stream().filter(book -> book.getId() == Integer.parseInt(idTxf.getText())).findFirst();
                    titleTxf.setEnabled(true);
                    bookToEdit.ifPresent(book -> titleTxf.setText(book.getTitle()));
                    authorTxf.setEnabled(true);
                    bookToEdit.ifPresent(book -> authorTxf.setText(book.getAuthor()));
                    copiesTxf.setEnabled(true);
                    bookToEdit.ifPresent(book -> copiesTxf.setText(Integer.toString(book.getAvailableCopies())));
                    submitBtn.setEnabled(true);
                    editBookBtn.setText("Edit Book");
                }
            }
        });
        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                 if (checkRequirements(currentAction)) {
                     titleTxf.setEnabled(false);
                     authorTxf.setEnabled(false);
                     copiesTxf.setEnabled(false);
                     idTxf.setEnabled(false);
                     submitBtn.setEnabled(false);
                     switch (currentAction){
                         case "addBook":
                             addBook(library, titleTxf.getText(), authorTxf.getText(), Integer.parseInt(copiesTxf.getText()));
                             break;
                         case "deleteBook":
                             deleteBook(library, Integer.parseInt(idTxf.getText()));
                             break;
                         case "editBook":
                             updateBook(library, titleTxf.getText(), authorTxf.getText(), Integer.parseInt(copiesTxf.getText()), Integer.parseInt(idTxf.getText()));
                             break;
                     }
                 }
                 setRows(library);
                 titleTxf.setText("");
                 authorTxf.setText("");
                 copiesTxf.setText("");
                 idTxf.setText("");
            }
        });
    }
    public static void addBook(LibraryDB library, String title, String author, int copies){
        library.addBook(title,author,copies);
    }
    public static void deleteBook(LibraryDB library, int bookId){
        library.deleteBook(bookId);
    }
    public static void updateBook(LibraryDB library, String title, String author, int copies, int bookId){
        library.updateBook(bookId,title,author,copies);
    }
    public boolean checkRequirements(String currentAction){
        boolean hasRequirements = false;
        switch (currentAction){
            case "addBook":
                if (!titleTxf.getText().isEmpty() && !authorTxf.getText().isEmpty() && !copiesTxf.getText().isEmpty())
                    hasRequirements = true;
                break;
            case "deleteBook":
                if (!idTxf.getText().isEmpty())
                    hasRequirements = true;
                break;
            case "editBook":
                if (!idTxf.getText().isEmpty() && !titleTxf.getText().isEmpty() && !authorTxf.getText().isEmpty() && !copiesTxf.getText().isEmpty())
                    hasRequirements = true;
                break;
        }
        return hasRequirements;
    }
    private void setRows(LibraryDB library) {
        model.setRowCount(0);
        for(Book book : library.books)
        {
            model.addRow(new Object[]{book.getId() ,book.getTitle(), book.getAuthor(), book.getAvailableCopies()});
        }
    }
}
