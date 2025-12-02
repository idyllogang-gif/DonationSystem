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
import javax.swing.table.DefaultTableModel;

public class ViewDonationsForm extends JFrame {

    public ViewDonationsForm(DonationSystem system) {

        setTitle("View Donations");
        setSize(600,300);
        setLayout(null);
        setLocationRelativeTo(null);

        String[] columns = {"Donor Name", "Type", "Quantity", "Urgency", "Category"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20,20,550,220);

        add(scroll);

        for (Donation d : system.getDonations()) {
            model.addRow(new Object[]{
                d.getDonorName(),
                d.getDonationType(),
                d.getQuantity(),
                d.getUrgency(),
                d.getCategory()
            });
        }
    }
}