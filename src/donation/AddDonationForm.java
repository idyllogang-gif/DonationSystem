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

public class AddDonationForm extends JFrame {

    private JTextField txtName, txtQuantity;
    private JComboBox<String> cmbType, cmbUrgency;
    private DonationSystem system;

    public AddDonationForm(DonationSystem system) {
        this.system = system;

        setTitle("Add Donation");
        setSize(350,300);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblName = new JLabel("Donor Name:");
        JLabel lblType = new JLabel("Type:");
        JLabel lblQty = new JLabel("Quantity:");
        JLabel lblUrg = new JLabel("Urgency:");

        txtName = new JTextField();
        txtQuantity = new JTextField();

        cmbType = new JComboBox<>(new String[]{"Food", "Water", "Clothes", "Medicine", "Hygiene Kits"});
        cmbUrgency = new JComboBox<>(new String[]{"Normal", "Urgent"});

        JButton btnSave = new JButton("Save Donation");

        lblName.setBounds(20,20,100,25);
        txtName.setBounds(140,20,150,25);

        lblType.setBounds(20,60,100,25);
        cmbType.setBounds(140,60,150,25);

        lblQty.setBounds(20,100,100,25);
        txtQuantity.setBounds(140,100,150,25);

        lblUrg.setBounds(20,140,100,25);
        cmbUrgency.setBounds(140,140,150,25);

        btnSave.setBounds(100,190,140,30);

        add(lblName); add(txtName);
        add(lblType); add(cmbType);
        add(lblQty); add(txtQuantity);
        add(lblUrg); add(cmbUrgency);
        add(btnSave);

        btnSave.addActionListener(e -> saveDonation());
    }

    private void saveDonation() {
        try {
            String name = txtName.getText();
            String type = cmbType.getSelectedItem().toString();
            int qty = Integer.parseInt(txtQuantity.getText());
            String urgency = cmbUrgency.getSelectedItem().toString();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter donor name!");
                return;
            }

            Donation donation;

            if (urgency.equals("Urgent")) {
                donation = new UrgentDonation(name, type, qty);
            } else {
                donation = new Donation(name, type, qty, "Normal");
            }

            system.addDonation(donation);
            JOptionPane.showMessageDialog(this, "Donation Saved!");
            dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }
}

