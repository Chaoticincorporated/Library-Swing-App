package org.example.forms;

import org.example.Services.LibraryDB;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * Maxwell Schriner
 */
public class BookReturn extends BaseFrame{
    private JPanel bookReturnPnl;
    private JButton returnBtn;
    private JButton borrowBookBtn;
    private JButton returnBookBtn;
    private JTextField bookIdTxf;
    private JTextField borrowerIdTxf;
    private JTextArea appResponseTbx;

    private LibraryDB library = LibraryDB.getInstance();

    public BookReturn(){
        super(500,500);
        setContent(bookReturnPnl);

        returnBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new MainMenu();
                dispose();
            }
        });
        borrowBookBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                borrowBook(library, Integer.parseInt(borrowerIdTxf.getText()), Integer.parseInt(bookIdTxf.getText()));
                borrowerIdTxf.setText("");
                bookIdTxf.setText("");
            }
        });
        returnBookBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                returnBook(library, Integer.parseInt(borrowerIdTxf.getText()), Integer.parseInt(bookIdTxf.getText()));
                borrowerIdTxf.setText("");
                bookIdTxf.setText("");
            }
        });
    }
    public void borrowBook(LibraryDB library, int borrowerId, int bookId){
        library.borrowBook(bookId,borrowerId,appResponseTbx);
    }
    public static void returnBook(LibraryDB library, int borrowerId, int bookId){
        library.returnBook(bookId,borrowerId);
    }
}
