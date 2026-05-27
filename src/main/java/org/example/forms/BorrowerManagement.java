package org.example.forms;

import org.example.Models.Book;
import org.example.Models.Borrower;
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
public class BorrowerManagement extends BaseFrame {
    private JPanel borrowerManagementPnl;
    private JButton returnBtn;
    private JTable borrowersTbl;
    private JButton addBorrowerBtn;
    private JButton deleteBorrowerBtn;
    private JButton editBorrowerBtn;
    private JButton submitBtn;
    private JTextField nameTxf;
    private JTextField emailTxf;
    private JTextField idTxf;

    private LibraryDB library = LibraryDB.getInstance();
    private DefaultTableModel model;

    private String currentAction;

    public BorrowerManagement(){
        super(500,500);
        setContent(borrowerManagementPnl);

        String[] columnHeaders = {"Id", "Name", "Email"};
        model = new DefaultTableModel(columnHeaders, 0);
        setRows(library);

        borrowersTbl.setModel(model);

        returnBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new MainMenu();
                dispose();
            }
        });
        addBorrowerBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentAction = "addBorrower";
                nameTxf.setEnabled(true);
                emailTxf.setEnabled(true);
                submitBtn.setEnabled(true);
            }
        });
        deleteBorrowerBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentAction = "deleteBorrower";
                idTxf.setEnabled(true);
                submitBtn.setEnabled(true);
            }
        });
        editBorrowerBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentAction = "editBorrower";
                if (idTxf.getText().isEmpty()) {
                    editBorrowerBtn.setText("Get Borrowers Details");
                    idTxf.setEnabled(true);
                } else {
                    Optional<Borrower> borrowerToEdit = library.borrowers.stream().filter(borrower -> borrower.getId() == Integer.parseInt(idTxf.getText())).findFirst();
                    nameTxf.setEnabled(true);
                    borrowerToEdit.ifPresent(borrower -> nameTxf.setText(borrower.getName()));
                    emailTxf.setEnabled(true);
                    borrowerToEdit.ifPresent(borrower -> emailTxf.setText(borrower.getEmail()));
                    submitBtn.setEnabled(true);
                    editBorrowerBtn.setText("Edit Borrower");
                }
            }
        });
        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (checkRequirements(currentAction)) {
                    nameTxf.setEnabled(false);
                    emailTxf.setEnabled(false);
                    idTxf.setEnabled(false);
                    submitBtn.setEnabled(false);
                    switch (currentAction){
                        case "addBorrower":
                            addBorrower(library, nameTxf.getText(), emailTxf.getText());
                            break;
                        case "deleteBorrower":
                            deleteBorrower(library, Integer.parseInt(idTxf.getText()));
                            break;
                        case "editBorrower":
                            updateBorrower(library, Integer.parseInt(idTxf.getText()), nameTxf.getText(), emailTxf.getText());
                            break;
                    }
                }
                setRows(library);
                nameTxf.setText("");
                emailTxf.setText("");
                idTxf.setText("");
            }
        });
    }
    public static void addBorrower(LibraryDB library,String name, String email){
        library.addBorrower(name,email);
    }
    public static void deleteBorrower(LibraryDB library, int borrowerId){
        library.deleteBook(borrowerId);
    }
    public static void updateBorrower(LibraryDB library, int borrowerId, String name, String email){
        library.updateBorrower(borrowerId,name,email);
    }
    public boolean checkRequirements(String currentAction){
        boolean hasRequirements = false;
        switch (currentAction){
            case "addBorrower":
                if (!nameTxf.getText().isEmpty() && !emailTxf.getText().isEmpty())
                    hasRequirements = true;
                break;
            case "deleteBorrower":
                if (!idTxf.getText().isEmpty())
                    hasRequirements = true;
                break;
            case "editBorrower":
                if (!idTxf.getText().isEmpty() && !nameTxf.getText().isEmpty() && !emailTxf.getText().isEmpty())
                    hasRequirements = true;
                break;
        }
        return hasRequirements;
    }
    private void setRows(LibraryDB library) {
        model.setRowCount(0);
        for(Borrower borrower : library.borrowers)
        {
            model.addRow(new Object[]{borrower.getId() ,borrower.getName(), borrower.getEmail()});
        }
    }
}
