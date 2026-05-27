package org.example.forms;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * Maxwell Schriner
 */
public class BaseFrame extends JFrame {
    public BaseFrame(int width, int height){
        setSize(width, height);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    public void setContent(JPanel content){
        setContentPane(content);
        setVisible(true);
    }
}
