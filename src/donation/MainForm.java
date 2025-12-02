/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package donation;

/**
 *
 * @author danilo cabatingan
 */
import javax.swing.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class MainForm extends JFrame {

    private DonationSystem system;

    public MainForm() {

        system = new DonationSystem();

        setTitle("Disaster Relief Donation Management System");
        setSize(450,300);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton btnAdd = new JButton("Add Donation");
        JButton btnView = new JButton("View Donations");
        JButton btnExit = new JButton("Exit");

        btnAdd.setBounds(140,60,160,30);
        btnView.setBounds(140,110,160,30);
        btnExit.setBounds(140,160,160,30);

        add(btnAdd);
        add(btnView);
        add(btnExit);

        btnAdd.addActionListener(e -> new AddDonationForm(system).setVisible(true));
        btnView.addActionListener(e -> new ViewDonationsForm(system).setVisible(true));
        btnExit.addActionListener(e -> System.exit(0));
    }
}
