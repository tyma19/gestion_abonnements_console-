package transport;

import transport.exception.AbonnementDejaSouscritException;
import transport.exception.LimiteAbonnementException;
import transport.exception.UsagerInexistantException;
import transport.model.Abonnement;
import transport.model.AbonnementAnnuel;
import transport.model.AbonnementEtudiant;
import transport.model.AbonnementMensuel;
import transport.model.Usager;
import transport.service.GestionAbonnements;
import transport.service.GestionSouscriptions;
import transport.service.GestionUsagers;

import java.util.List;
import java.util.Scanner;
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final GestionAbonnements gestionAbonnements = new GestionAbonnements();
    private static final GestionUsagers gestionUsagers = new GestionUsagers();
    private static final GestionSouscriptions gestionSouscriptions = new GestionSouscriptions(gestionUsagers);

    public static void main(String[] args) {
        boolean continuer = true;
        while (continuer) {
            afficherMenu();
            String choix = lireTexte("Votre choix : ");
            switch (choix) {
                case "1": ajouterAbonnement(); break;
                case "2": ajouterUsager(); break;
                case "3": souscrireAbonnement(); break;
                case "4": afficherAbonnementsUsager(); break;
                case "5": listerUsagers(); break;
                case "6": listerAbonnements(); break;
                case "7": rechercherAbonnementParType(); break;
                case "8": afficherPrixMoyen(); break;
                case "9": afficherTotalRevenus(); break;
                case "0": continuer = false; break;
                default: System.out.println("Choix invalide, réessayez.");
            }
        }
        System.out.println("Au revoir !");
    }

    private static void afficherMenu() {
        System.out.println();
        System.out.println("===== ABONNEMENTS DE TRANSPORT =====");
        System.out.println("1. Ajouter un abonnement");
        System.out.println("2. Ajouter un usager");
        System.out.println("3. Souscrire un abonnement pour un usager");
        System.out.println("4. Afficher les abonnements d'un usager");
        System.out.println("5. Lister tous les usagers");
        System.out.println("6. Lister tous les abonnements");
        System.out.println("7. Rechercher un abonnement par type");
        System.out.println("8. Calculer le prix moyen des abonnements");
        System.out.println("9. Afficher le total des revenus");
        System.out.println("0. Quitter");
    }

    // ---------- Actions du menu ----------

    private static void ajouterAbonnement() {
        System.out.println("Type : 1) Mensuel  2) Annuel  3) Etudiant");
        String type = lireTexte("Type : ");
        try {
            String code = lireTexte("Code : ");
            double prix = lireDouble("Prix : ");
            Abonnement ab;
            switch (type) {
                case "1":
                    ab = new AbonnementMensuel(code, prix);
                    break;
                case "2":
                    ab = new AbonnementAnnuel(code, prix);
                    break;
                case "3":
                    int duree = lireEntier("Durée en jours (>= 7) : ");
                    double remise = lireDouble("Remise en % (0 à 50) : ");
                    ab = new AbonnementEtudiant(code, prix, duree, remise);
                    break;
                default:
                    System.out.println("Type invalide.");
                    return;
            }
            gestionAbonnements.ajouterAbonnement(ab);
            System.out.println("Abonnement ajouté : " + ab);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private static void ajouterUsager() {
        try {
            String id = lireTexte("Numéro d'identification : ");
            String nom = lireTexte("Nom : ");
            String email = lireTexte("Email : ");
            int age = lireEntier("Âge : ");
            Usager u = new Usager(id, nom, email, age);
            gestionUsagers.ajouterUsager(u);
            System.out.println("Usager ajouté : " + u);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private static void souscrireAbonnement() {
        String idUsager = lireTexte("Numéro de l'usager : ");
        String code = lireTexte("Code de l'abonnement : ");
        Abonnement ab = gestionAbonnements.rechercherParCode(code);
        if (ab == null) {
            System.out.println("Aucun abonnement avec le code : " + code);
            return;
        }
        try {
            gestionSouscriptions.souscrire(idUsager, ab);
            System.out.println("Souscription réussie.");
        } catch (UsagerInexistantException e) {
            System.out.println("Usager introuvable : " + e.getMessage());
        } catch (AbonnementDejaSouscritException e) {
            System.out.println("Doublon : " + e.getMessage());
        } catch (LimiteAbonnementException e) {
            System.out.println("Limite atteinte : " + e.getMessage());
        }
    }

    private static void afficherAbonnementsUsager() {
        String idUsager = lireTexte("Numéro de l'usager : ");
        try {
            List<Abonnement> liste = gestionSouscriptions.abonnementsUsager(idUsager);
            if (liste.isEmpty()) {
                System.out.println("Cet usager n'a aucun abonnement.");
            } else {
                liste.forEach(System.out::println);
            }
        } catch (UsagerInexistantException e) {
            System.out.println("Usager introuvable : " + e.getMessage());
        }
    }

    private static void listerUsagers() {
        List<Usager> usagers = gestionUsagers.getTous();
        if (usagers.isEmpty()) {
            System.out.println("Aucun usager enregistré.");
        } else {
            usagers.forEach(System.out::println);
        }
    }

    private static void listerAbonnements() {
        List<Abonnement> abonnements = gestionAbonnements.trierParPrixAsc();
        if (abonnements.isEmpty()) {
            System.out.println("Aucun abonnement enregistré.");
        } else {
            System.out.println("(triés par prix croissant)");
            abonnements.forEach(System.out::println);
        }
    }

    private static void rechercherAbonnementParType() {
        String type = lireTexte("Type (Mensuel, Annuel, Etudiant) : ");
        List<Abonnement> resultat = gestionAbonnements.rechercherParType(type);
        if (resultat.isEmpty()) {
            System.out.println("Aucun abonnement de type " + type + ".");
        } else {
            resultat.forEach(System.out::println);
        }
    }

    private static void afficherPrixMoyen() {
        System.out.printf("Prix moyen des abonnements : %.2f FCFA%n", gestionAbonnements.calculerPrixMoyen());
    }

    private static void afficherTotalRevenus() {
        System.out.printf("Nombre de souscriptions : %d%n", gestionSouscriptions.nombreTotalSouscriptions());
        System.out.printf("Total des revenus : %.2f FCFA%n", gestionSouscriptions.totalRevenuActuel());
    }

    // ---------- Saisie sécurisée ----------

    private static String lireTexte(String message) {
        System.out.print(message);
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    private static int lireEntier(String message) {
        while (true) {
            try {
                return Integer.parseInt(lireTexte(message));
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre entier.");
            }
        }
    }

    private static double lireDouble(String message) {
        while (true) {
            try {
                return Double.parseDouble(lireTexte(message).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre valide.");
            }
        }
    }
}
