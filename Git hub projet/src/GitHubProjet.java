/* Programme de gestion d'un carnet de contacts
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


/**
 *
 * @author foxan
 */
public class GitHubProjet {

    /**
     * @param args the command line arguments
     */
    public static void rechercher(Contact[] contacts, String nom){
        boolean trouve = false;
        for(int i = 0; i<contacts.length; i++){
           if(contacts[i].getNom().equals(nom)) {
                System.out.println("Trouvé : " + contacts[i]);
                trouve = true;
           }
        }
        if (trouve == false) {
            System.out.println("Contact introuvable");
        }
    }
    public static void main(String[] args) {
        System.out.println("Bienvenue dans mon carnet de contacts");
        Contact[] contacts = new Contact[2];
        contacts[0] = new Contact("Alice", "0601020304");
        contacts[1] = new Contact("Bob", "0605060708");

        for (int i = 0; i < contacts.length; i++) {
            System.out.println(contacts[i]);
        }
        rechercher(contacts, "Alice");
        rechercher(contacts, "Zoé");
    }
}


