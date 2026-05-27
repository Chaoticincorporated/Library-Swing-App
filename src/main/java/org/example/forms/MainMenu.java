package org.example.forms;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * Maxwell Schriner
 */
public class MainMenu extends BaseFrame{
    private JPanel menuPanel;
    private JButton manageBooksBtn;
    private JButton manageBorrowersBtn;
    private JButton bookCheckoutBtn;
    private JLabel aboutLbl;

    public MainMenu(){
        super(500,500);
        setContent(menuPanel);

        JMenuBar mainMenuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");
        JMenuItem exitMenuItem = new JMenuItem("Exit");
        mainMenuBar.add(menuFile);
        menuFile.add(exitMenuItem);
        JMenu menuHelp = new JMenu("Help");
        JMenuItem aboutMenuItem = new JMenuItem("About");
        mainMenuBar.add(menuHelp);
        menuHelp.add(aboutMenuItem);

        setJMenuBar(mainMenuBar);

        exitMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        aboutMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                aboutLbl.setText("Maxwell Schriner");
            }
        });
        manageBooksBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new BookManagement();
                dispose();
            }
        });
        manageBorrowersBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new BorrowerManagement();
                dispose();
            }
        });
        bookCheckoutBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new BookReturn();
                dispose();
            }
        });
    }
}
