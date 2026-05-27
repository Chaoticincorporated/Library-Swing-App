package org.example.DAO;

import org.example.Models.BorrowedBooks;
import org.example.Services.LibraryDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

/*
 * Maxwell Schriner
 */
public class BorrowedBooksDAO {
    private Connection connection;

    public BorrowedBooksDAO() {
        this.connection = LibraryDB.getInstance().getConnection();
    }

    public ArrayList<BorrowedBooks> getAll(){
        ArrayList<BorrowedBooks> borrowedBooks = new ArrayList<>();

        try {
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM borrowed_books");
            ResultSet rs = preparedStatement.executeQuery();

            while(rs.next()){

                borrowedBooks.add(new BorrowedBooks(rs.getInt("id"),rs.getInt("book_id"),rs.getInt("borrower_id"),rs.getString("borrow_date"),rs.getString("return_date")));
            }
        } catch (SQLException e) {
            //
        }

        return borrowedBooks;
    }
    public void borrow(int bookId, int borrowerId, int countChange) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO borrowed_books (book_id, borrower_id, borrow_date) VALUES (?,?,?)");
            preparedStatement.setInt(1, bookId);
            preparedStatement.setInt(2,borrowerId);
            preparedStatement.setString(3, LocalDate.now().toString());
            preparedStatement.execute();
            updateBookCount(bookId, countChange);
        } catch (SQLException e) {
            // do something because we have an error
        }
    }
    public void returnBook(int bookId, int borrowerId, int countChange){
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE borrowed_books set return_date = ? WHERE book_id = ? AND borrower_id = ?");
            preparedStatement.setString(1, LocalDate.now().toString());
            preparedStatement.setInt(2, bookId);
            preparedStatement.setInt(3,borrowerId);
            preparedStatement.execute();
            updateBookCount(bookId, countChange);
        } catch (SQLException e) {
            // do something because we have an error
        }
    }
    public void updateBookCount(int bookId, int countChange){
        try{
            IO.println(countChange);
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE books set available_copies = ? WHERE id = ? ");
            preparedStatement.setInt(1, countChange);
            preparedStatement.setInt(2, bookId);
            preparedStatement.execute();
            IO.println("test5");
        }catch (SQLException e) {
            // do something because we have an error
        }
    }
}
