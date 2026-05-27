package org.example.Services;

import org.example.DAO.BooksDAO;
import org.example.DAO.BorrowedBooksDAO;
import org.example.DAO.BorrowerDAO;
import org.example.Models.Book;
import org.example.Models.BorrowedBooks;
import org.example.Models.Borrower;

import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;

/*
 * Maxwell Schriner
 */
public class LibraryDB {
    private static LibraryDB instance;
    private static String DATABASE_URL = "jdbc:sqlite:resources/Books.db";
    private Connection connection;

    public ArrayList<Book> books;
    public ArrayList<Borrower> borrowers;
    public ArrayList<BorrowedBooks> borrowedBooks;

    private static BooksDAO bookDAO = new BooksDAO();
    private static BorrowerDAO borrowerDAO = new BorrowerDAO();
    private static BorrowedBooksDAO borrowedBooksDAO = new BorrowedBooksDAO();

    //Instance and Connection functions
    private LibraryDB(){
        try{
            connection = DriverManager.getConnection(DATABASE_URL);
            //pullFromDB();
        }catch(SQLException e){
            //
            System.out.println(e);
        }
    }
    public static LibraryDB getInstance() {
        if(instance == null){
            instance = new LibraryDB();
        }
        return instance;
    }
    public Connection getConnection(){return connection;}

    //DB interaction Functions
    public void pullFromDB(){
        books = bookDAO.getAll();
        borrowers = borrowerDAO.getAll();
        borrowedBooks = borrowedBooksDAO.getAll();
    }

    public void addBook(String title, String author, int availableCopies){
        bookDAO.add(new Book(0, title, author, availableCopies));
        pullFromDB();
    }
    public void updateBook(int id, String title, String author, int availableCopies){
        if (books.stream().anyMatch(book -> book.getId() == id)){
            bookDAO.update(new Book(id, title, author, availableCopies));
            pullFromDB();
        }
        else{
            IO.println("A book with that Id does not exist.");
        }
    }
    public void deleteBook(int id){
        if (books.stream().anyMatch(book -> book.getId() == id)){
            bookDAO.delete(id);
            pullFromDB();
        }
        else{
            IO.println("A book with that Id does not exist.");
        }
    }
    public void addBorrower(String name, String email){
        borrowerDAO.add(new Borrower(0, name, email));
        pullFromDB();
    }
    public void updateBorrower(int id, String name, String email){
        if (borrowers.stream().anyMatch(borrower -> borrower.getId() == id)){
            borrowerDAO.update(new Borrower(id, name, email));
            pullFromDB();
        }
        else{
            IO.println("A borrower with that Id does not exist.");
        }
    }
    public void deleteBorrower(int id){
        if (borrowers.stream().anyMatch(borrower -> borrower.getId() == id)){
            borrowerDAO.delete(id);
            pullFromDB();
        }
        else{
            IO.println("A borrower with that Id does not exist.");
        }
    }

    public void borrowBook(int bookId, int borrowerId, JTextArea appResponseTbx){
        IO.println("test1");
        if (borrowedBooks.isEmpty() || borrowedBooks.stream()
                .noneMatch(borrowedBooks -> borrowedBooks.getBookId() == bookId && borrowedBooks.getBorrowerId() == borrowerId))
        {
            IO.println("test2");
            if(books.get(bookId-1).getAvailableCopies() > 0){
                IO.println("test3");
                borrowedBooksDAO.borrow(bookId,borrowerId, books.get(bookId-1).getAvailableCopies()-1);
                pullFromDB();
            }
            else{
                appResponseTbx.setText("No more copies.");
            }
        }
        else{
            appResponseTbx.setText("This user has already borrowed this book!");
        }
    }
    public void returnBook(int bookId, int borrowerId){
        borrowedBooksDAO.returnBook(bookId,borrowerId, books.get(bookId-1).getAvailableCopies()+1);
        pullFromDB();
    }
}
