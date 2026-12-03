package techstore;

import java.util.ArrayList;
import java.util.Scanner;

public class TechStore {
    static ArrayList<Integer> ids = new ArrayList<>();
    static ArrayList<String> references = new ArrayList<>();
    static ArrayList<String> noms = new ArrayList<>();
    static ArrayList<Double> prix = new ArrayList<>();
    static int compteurId = 1;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        afficherAccueil();
        initialiserStock();
        System.out.println("\n--- Identification ---");
        System.out.println("1. Gérant");
        System.out.println("2. Client");
        System.out.print("Votre profil : ");
        int profil = scanner.nextInt();
        scanner.nextLine();
        if (profil == 1) {
            menuGerant(scanner);
        }
        else if (profil == 2) {
            menuClient(scanner);
        }
        else {
            System.out.println("Profil invalide. Fermeture de l'application.");
        }
        scanner.close();
    }
    public static void afficherAccueil() {
        System.out.println("=========================================");
        System.out.println("      BIENVENUE CHEZ TECHSTORE !         ");
        System.out.println("=========================================");
    }
    public static void initialiserStock() {
        ajouterArticle("PC Portable Dell Latitude", 2450.0);
        ajouterArticle("Micro Casque 588 Filaire", 45.0);
        ajouterArticle("Souris Sans Fil Logitech", 89.5);
        ajouterArticle("Écran Samsung 24 pouces", 520.0);
    }
    public static void menuClient(Scanner scanner) {
        int choix;
        do {
            System.out.println("\n----- Espace Client -----");
            System.out.println("1. Consulter les articles (prix croissant)");
            System.out.println("2. Consulter les articles (prix décroissant)");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            switch (choix) {
                case 1:
                    affichageCroissant();
                    break;
                case 2:
                    affichageDecroissant();
                    break;
                case 0:
                    System.out.println("Merci de votre visite chez TechStore !");
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez réessayer.");
            }
        } while (choix != 0);
    }
    public static String genererReference(String nom, int id) {
        String nomNettoye = nom.replaceAll("\\s+", "").toUpperCase();
        String prefixe = nomNettoye.length() >= 3 ? nomNettoye.substring(0, 3) : nomNettoye;
        return prefixe + "-" + String.format("%03d", id);
    }
    public static void ajouterArticle(String nom, double prixArticle) {
        int id = compteurId++;
        String ref = genererReference(nom, id);
        ids.add(id);
        references.add(ref);
        noms.add(nom);
        prix.add(prixArticle);
    }
    public static void modifierArticle(String refRecherchee, double nouveauPrix) {
        int index = -1;
        for (int i = 0; i < references.size(); i++) {
            if (references.get(i).equalsIgnoreCase(refRecherchee)) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            prix.set(index, nouveauPrix);
            System.out.println("Succès : Le prix de l'article [" + refRecherchee + "] a été mis à jour à " + nouveauPrix + " TND.");
        } else {
            System.out.println("Erreur : Référence '" + refRecherchee + "' introuvable.");
        }
    }
    public static void afficherStockBrut() {
        if (ids.isEmpty()) {
            System.out.println("Le stock est vide.");
            return;
        }
        System.out.println("\n--- État actuel du stock ---");
        for (int i = 0; i < ids.size(); i++) {
            System.out.printf("ID: %d | Réf: %-10s | Nom: %-28s | Prix: %.2f TND%n",
                    ids.get(i), references.get(i), noms.get(i), prix.get(i));
        }
    }
    public static void affichageCroissant() {
        if (ids.isEmpty()) {
            System.out.println("Le stock est vide.");
            return;
        }
        ArrayList<Integer> indices = new ArrayList<>();
        for (int i = 0; i < ids.size(); i++) {
            indices.add(i);
        }
        for (int i = 0; i < indices.size() - 1; i++) {
            for (int j = 0; j < indices.size() - 1 - i; j++) {
                int idx1 = indices.get(j);
                int idx2 = indices.get(j + 1);
                if (prix.get(idx1) > prix.get(idx2)) {
                    indices.set(j, idx2);
                    indices.set(j + 1, idx1);
                }
            }
        }
        System.out.println("\n--- Articles par prix CROISSANT ---");
        for (int idx : indices) {
            System.out.printf("ID: %d | Réf: %-10s | Nom: %-28s | Prix: %.2f TND%n",
                    ids.get(idx), references.get(idx), noms.get(idx), prix.get(idx));
        }
    }
    public static void affichageDecroissant() {
        if (ids.isEmpty()) {
            System.out.println("Le stock est vide.");
            return;
        }
        ArrayList<Integer> indices = new ArrayList<>();
        for (int i = 0; i < ids.size(); i++) {
            indices.add(i);
        }
        for (int i = 0; i < indices.size() - 1; i++) {
            for (int j = 0; j < indices.size() - 1 - i; j++) {
                int idx1 = indices.get(j);
                int idx2 = indices.get(j + 1);
                if (prix.get(idx1) < prix.get(idx2)) {
                    indices.set(j, idx2);
                    indices.set(j + 1, idx1);
                }
            }
        }

        System.out.println("\n--- Articles par prix DÉCROISSANT ---");
        for (int idx : indices) {
            System.out.printf("ID: %d | Réf: %-10s | Nom: %-28s | Prix: %.2f TND%n",
                    ids.get(idx), references.get(idx), noms.get(idx), prix.get(idx));
        }
    }
    public static void supprimerArticle(String refRecherchee) {
        int index = -1;
        for (int i = 0; i < references.size(); i++) {
            if (references.get(i).equalsIgnoreCase(refRecherchee)) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            String nomSupprime = noms.get(index);
            // Suppression synchronisée dans toutes les listes
            ids.remove(index);
            references.remove(index);
            noms.remove(index);
            prix.remove(index);
            System.out.println("Succès : L'article '" + nomSupprime + "' (Réf: " + refRecherchee + ") a été supprimé.");
        } else {
            System.out.println("Erreur : La référence '" + refRecherchee + "' est introuvable.");
        }
    }
    public static void menuGerant(Scanner scanner) {
        afficherStockBrut();
        int choix;
        do {
            System.out.println("\n========== TECHSTORE ==========");
            System.out.println("1. Ajouter un article");
            System.out.println("2. Modifier un article");
            System.out.println("3. Consulter les articles");
            System.out.println("4. Supprimer un article");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine();
            switch (choix) {
                case 1:
                    System.out.print("Nom de l'article : ");
                    String nom = scanner.nextLine();
                    System.out.print("Prix (TND) : ");
                    double prixArt = scanner.nextDouble();
                    scanner.nextLine();
                    ajouterArticle(nom, prixArt);
                    System.out.println("Article ajouté avec succès ! (Réf générée : " + references.get(references.size() - 1) + ")");
                    break;
                case 2:
                    System.out.print("Référence de l'article à modifier : ");
                    String refModif = scanner.nextLine();
                    System.out.print("Nouveau prix (TND) : ");
                    double nvPrix = scanner.nextDouble();
                    scanner.nextLine();
                    modifierArticle(refModif, nvPrix);
                    break;
                case 3:
                    int sousChoix;
                    do {
                        System.out.println("\n----- Consultation du stock -----");
                        System.out.println("1. Affichage par prix croissant");
                        System.out.println("2. Affichage par prix décroissant");
                        System.out.println("0. Retour au menu principal");
                        System.out.print("Votre choix : ");
                        sousChoix = scanner.nextInt();
                        scanner.nextLine();

                        switch (sousChoix) {
                            case 1:
                                affichageCroissant();
                                break;
                            case 2:
                                affichageDecroissant();
                                break;
                            case 0:
                                break;
                            default:
                                System.out.println("Choix invalide dans le sous-menu.");
                        }
                    } while (sousChoix != 0);
                    break;

                case 4:
                    System.out.print("Référence de l'article à supprimer : ");
                    String refSupp = scanner.nextLine();
                    supprimerArticle(refSupp);
                    break;

                case 0:
                    System.out.println("Fermeture de l'application TechStore. Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide. Veuillez saisir une option entre 0 et 4.");
            }
        }
        while (choix != 0);
    }
}