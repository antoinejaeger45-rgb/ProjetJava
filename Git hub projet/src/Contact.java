/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author foxan
 */
public class Contact {
    private String nom;
    private String telephone;
    public Contact(String nom, String telephone){
        this.nom = nom;
        this.telephone = telephone;
    }
    public String getNom() { return nom; }
    public String getTelephone() { return telephone; }

    @Override
    public String toString() {
        return nom + " : " + telephone;
    }
}
