package com.library;

import com.library.ui.MainFrame;
import javax.swing.SwingUtilities;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
        sc.close();
    }
}
