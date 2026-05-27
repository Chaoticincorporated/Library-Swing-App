package org.example;

import org.example.Models.Book;
import org.example.Models.BorrowedBooks;
import org.example.Models.Borrower;
import org.example.Services.LibraryDB;
import org.example.forms.MainMenu;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/*
* Maxwell Schriner
*/
public class Main {
    static void main() {
        LibraryDB library = LibraryDB.getInstance();
        library.pullFromDB();
        new MainMenu();

        //libraryMenu(scanner,library);
    }
}
