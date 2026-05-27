package org.example.DAO;

import org.example.Models.Borrower;
import org.example.Services.LibraryDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/*
 * Maxwell Schriner
 */
public class BorrowerDAO {
    private Connection connection;

    public BorrowerDAO() {
        this.connection = LibraryDB.getInstance().getConnection();
    }

    public ArrayList<Borrower> getAll(){
        ArrayList<Borrower> borrowers = new ArrayList<>();

        try {
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM borrowers");
            ResultSet rs = preparedStatement.executeQuery();

            while(rs.next()){

                borrowers.add(new Borrower(rs.getInt("id"),rs.getString("name"),rs.getString("email")));
            }
        } catch (SQLException e) {
            //
        }

        return borrowers;
    }
    public void add(Borrower borrower) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO borrowers (name, email) VALUES (?,?)");
            preparedStatement.setString(1, borrower.getName());
            preparedStatement.setString(2, borrower.getEmail());
            preparedStatement.execute();
        } catch (SQLException e) {
            // do something because we have an error
        }
    }
    public void update(Borrower borrower) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE borrowers SET name = ?, email = ? WHERE id = ?");
            preparedStatement.setString(1, borrower.getName());
            preparedStatement.setString(2,borrower.getEmail());
            preparedStatement.setInt(3, borrower.getId());
            preparedStatement.execute();
        } catch (SQLException e) {
            // do something because we have an error
        }
    }
    public void delete(int id) {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM borrowers WHERE id = ?");
            preparedStatement.setInt(1, id);
            preparedStatement.execute();
        } catch (SQLException e) {
            // do something because we have an error
        }
    }
}
