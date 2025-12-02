/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package donation;

/**
 *
 * @author danilo cabatingan
 */
import java.util.ArrayList;

public class DonationSystem {
    private ArrayList<Donation> donations;

    public DonationSystem() {
        donations = new ArrayList<>();
    }

    public void addDonation(Donation donation) {
        donations.add(donation);
    }

    public ArrayList<Donation> getDonations() {
        return donations;
    }
}


