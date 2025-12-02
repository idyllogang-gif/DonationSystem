/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package donation;

/**
 *
 * @author danilo cabatingan
 */


public class Donation {
    protected String donorName;
    protected String donationType;
    protected int quantity;
    protected String urgency;

    public Donation(String donorName, String donationType, int quantity, String urgency) {
        this.donorName = donorName;
        this.donationType = donationType;
        this.quantity = quantity;
        this.urgency = urgency;
    }

    public String getDonorName() { return donorName; }
    public String getDonationType() { return donationType; }
    public int getQuantity() { return quantity; }
    public String getUrgency() { return urgency; }

    public String getCategory() {
        return "Regular Donation";
    }
}

