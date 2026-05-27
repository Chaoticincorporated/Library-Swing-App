package org.example.DAO;

import org.example.Models.Book;
import org.example.Services.LibraryDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/*
 * Maxwell Schriner
 */
public class BooksDAO {
    private Connection connection;

    public BooksDAO() {
        this.connection = LibraryDB.getInstance().getConnection();
    }

    public ArrayList<Book> getAll(){
        ArrayList<Book> books = new ArrayList<>();

        try {
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM books");
            ResultSet rs = preparedStatement.executeQuery();

            while(rs.next()){

                books.add(new Book(rs.getInt("id"),rs.getString("title"),rs.getString("author"),rs.getInt("available_copies")));
            }
        } catch (SQLException e) {
            //
        }

        return books;
    }
    public void add(Book book) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO books (title, author, available_copies) VALUES (?,?,?)");
            preparedStatement.setString(1, book.getTitle());
            preparedStatement.setString(2,book.getAuthor());
            preparedStatement.setInt(3, book.getAvailableCopies());
            preparedStatement.execute();
        } catch (SQLException e) {
            // do something because we have an error
        }
    }
    public void update(Book book) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE books SET title = ?, author = ?, available_copies = ? WHERE id = ?");
            preparedStatement.setString(1, book.getTitle());
            preparedStatement.setString(2,book.getAuthor());
            preparedStatement.setInt(3, book.getAvailableCopies());
            preparedStatement.setInt(4, book.getId());
            preparedStatement.execute();
        } catch (SQLException e) {
            // do something because we have an error
        }
    }
    public void delete(int id) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM books WHERE id = ?");
            preparedStatement.setInt(1, id);
            preparedStatement.execute();
        } catch (SQLException e) {
            // do something because we have an error
        }
    }
}
