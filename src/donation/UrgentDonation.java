/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package donation;

/**
 *
 * @author danilo cabatingan
 */
public class UrgentDonation extends Donation {

    public UrgentDonation(String donorName, String donationType, int quantity) {
        super(donorName, donationType, quantity, "Urgent");
    }

    @Override
    public String getCategory() {
        return "URGENT DONATION";
    }
}
