import java.util.Scanner;

public class GestionStock {

    private static final int TAILLE_MAX = 100;
    
    // Tableaux parallèles pour stocker les données des produits
    private static int[] codesProduits = new int[TAILLE_MAX];
    private static String[] nomsProduits = new String[TAILLE_MAX];
    private static int[] quantites = new int[TAILLE_MAX];
    private static double[] prix = new double[TAILLE_MAX];
    
    private static int nombreProduits = 0;
    
    // Scanner pour la saisie utilisateur
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int choix;
        
        System.out.println("=== BIENVENUE DANS L'APPLICATION DE GESTION DE STOCK ===\n");
        
        do {
            printMenu();
            System.out.print("Choisissez une option : ");
            choix = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (choix) {
                case 1:
                    System.out.println("\n--- AJOUTER UN PRODUIT ---");
                    ajouterProduitInterface();
                    break;
                case 2:
                    System.out.println("\n--- MODIFIER UN PRODUIT ---");
                    modifierProduitInterface();
                    break;
                case 3:
                    System.out.println("\n--- SUPPRIMER UN PRODUIT ---");
                    supprimerProduitInterface();
                    break;
                case 4:
                    System.out.println("\n--- LISTE DES PRODUITS ---");
                    afficherProduits();
                    break;
                case 5:
                    System.out.println("\n--- RECHERCHER UN PRODUIT ---");
                    rechercherProduitInterface();
                    break;
                case 6:
                    System.out.println("\n--- VALEUR TOTALE DU STOCK ---");
                    calculerValeurStock();
                    break;
                case 0:
                    System.out.println("\nMerci d'avoir utilisé l'application de gestion de stock !");
                    break;
                default:
                    System.out.println("\nOption invalide ! Veuillez choisir une option entre 0 et 6.");
            }
            
            if (choix != 0) {
                System.out.println("\nAppuyez sur Entrée pour continuer...");
                scanner.nextLine();
            }
            
        } while (choix != 0);
        
        scanner.close();
    }
    
    /**
     * Affiche le menu principal
     */
    public static void printMenu() {
        System.out.println("\n----- Gestion de Stock -----");
        System.out.println("1. Ajouter un produit");
        System.out.println("2. Modifier un produit");
        System.out.println("3. Supprimer un produit");
        System.out.println("4. Afficher la liste des produits");
        System.out.println("5. Rechercher un produit");
        System.out.println("6. Calculer la valeur totale du stock");
        System.out.println("0. Quitter");
        System.out.println();
    }
    
    /**
     * Interface pour ajouter un produit
     */
    private static void ajouterProduitInterface() {
        if (nombreProduits >= TAILLE_MAX) {
            System.out.println("Erreur : Le stock est plein ! Impossible d'ajouter plus de produits.");
            return;
        }
        
        System.out.print("Code du produit : ");
        int code = scanner.nextInt();
        scanner.nextLine();
        
        // Vérifier si le code existe déjà
        if (trouverIndexParCode(code) != -1) {
            System.out.println("Erreur : Un produit avec ce code existe déjà !");
            return;
        }
        
        System.out.print("Nom du produit : ");
        String nom = scanner.nextLine();
        
        System.out.print("Quantité en stock : ");
        int quantite = scanner.nextInt();
        
        System.out.print("Prix unitaire : ");
        double prixUnitaire = scanner.nextDouble();
        
        if (ajouterProduit(code, nom, quantite, prixUnitaire)) {
            System.out.println("Produit ajouté avec succès !");
        }
    }
    
    /**
     * Ajoute un produit dans les tableaux
     */
    public static boolean ajouterProduit(int code, String nom, int quantite, double prixUnitaire) {
        if (nombreProduits >= TAILLE_MAX) {
            return false;
        }
        
        // Vérifier si le code existe déjà
        if (trouverIndexParCode(code) != -1) {
            return false;
        }
        
        codesProduits[nombreProduits] = code;
        nomsProduits[nombreProduits] = nom;
        quantites[nombreProduits] = quantite;
        prix[nombreProduits] = prixUnitaire;
        nombreProduits++;
        
        return true;
    }
    
    /**
     * Interface pour modifier un produit
     */
    private static void modifierProduitInterface() {
        if (nombreProduits == 0) {
            System.out.println("Aucun produit en stock à modifier.");
            return;
        }
        
        System.out.print("Code du produit à modifier : ");
        int code = scanner.nextInt();
        scanner.nextLine();
        
        int index = trouverIndexParCode(code);
        if (index == -1) {
            System.out.println("Produit non trouvé avec ce code !");
            return;
        }
        
        System.out.println("Produit actuel : " + nomsProduits[index] + 
                          " (Quantité: " + quantites[index] + 
                          ", Prix: " + prix[index] + "€)");
        
        System.out.print("Nouveau nom du produit : ");
        String nouveauNom = scanner.nextLine();
        
        System.out.print("Nouvelle quantité : ");
        int nouvelleQuantite = scanner.nextInt();
        
        System.out.print("Nouveau prix : ");
        double nouveauPrix = scanner.nextDouble();
        
        if (modifierProduit(code, nouveauNom, nouvelleQuantite, nouveauPrix)) {
            System.out.println("Produit modifié avec succès !");
        }
    }
    
    /**
     * Modifie les informations d'un produit existant
     */
    public static boolean modifierProduit(int code, String nouveauNom, int nouvelleQuantite, double nouveauPrix) {
        int index = trouverIndexParCode(code);
        if (index == -1) {
            return false;
        }
        
        nomsProduits[index] = nouveauNom;
        quantites[index] = nouvelleQuantite;
        prix[index] = nouveauPrix;
        
        return true;
    }
    
    /**
     * Interface pour supprimer un produit
     */
    private static void supprimerProduitInterface() {
        if (nombreProduits == 0) {
            System.out.println("Aucun produit en stock à supprimer.");
            return;
        }
        
        System.out.print("Code du produit à supprimer : ");
        int code = scanner.nextInt();
        
        int index = trouverIndexParCode(code);
        if (index == -1) {
            System.out.println("Produit non trouvé avec ce code !");
            return;
        }
        
        System.out.println("Produit à supprimer : " + nomsProduits[index]);
        System.out.print("Confirmez-vous la suppression ? (o/n) : ");
        scanner.nextLine(); // Consommer la ligne restante
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("o") || confirmation.equalsIgnoreCase("oui")) {
            if (supprimerProduit(code)) {
                System.out.println("Produit supprimé avec succès !");
            }
        } else {
            System.out.println("Suppression annulée.");
        }
    }
    
    /**
     * Supprime un produit des tableaux
     */
    public static boolean supprimerProduit(int code) {
        int index = trouverIndexParCode(code);
        if (index == -1) {
            return false;
        }
        
        // Décaler tous les éléments suivants vers la gauche
        for (int i = index; i < nombreProduits - 1; i++) {
            codesProduits[i] = codesProduits[i + 1];
            nomsProduits[i] = nomsProduits[i + 1];
            quantites[i] = quantites[i + 1];
            prix[i] = prix[i + 1];
        }
        
        nombreProduits--;
        return true;
    }
    
    /**
     * Affiche la liste complète des produits
     */
    public static void afficherProduits() {
        if (nombreProduits == 0) {
            System.out.println("Aucun produit en stock.");
            return;
        }
        
        System.out.println("LISTE DES PRODUITS EN STOCK :");
        System.out.println("==================================================");
        System.out.printf("%-8s %-20s %-10s %-10s %-12s%n", 
                         "Code", "Nom", "Quantité", "Prix (€)", "Valeur (€)");
        System.out.println("==================================================");
        
        for (int i = 0; i < nombreProduits; i++) {
            double valeurProduit = quantites[i] * prix[i];
            System.out.printf("%-8d %-20s %-10d %-10.2f %-12.2f%n",
                             codesProduits[i], nomsProduits[i], quantites[i], 
                             prix[i], valeurProduit);
        }
        
        System.out.println("==================================================");
        System.out.println("Nombre total de produits : " + nombreProduits);
    }
    
    /**
     * Interface pour rechercher un produit
     */
    private static void rechercherProduitInterface() {
        if (nombreProduits == 0) {
            System.out.println("Aucun produit en stock à rechercher.");
            return;
        }
        
        System.out.print("Nom du produit à rechercher : ");
        String nom = scanner.nextLine();
        
        int index = rechercherProduit(nom);
        
        if (index != -1) {
            System.out.println("\nProduit trouvé :");
            System.out.println("================");
            System.out.println("Code : " + codesProduits[index]);
            System.out.println("Nom : " + nomsProduits[index]);
            System.out.println("Quantité : " + quantites[index]);
            System.out.println("Prix unitaire : " + prix[index] + "€");
            System.out.println("Valeur totale : " + (quantites[index] * prix[index]) + "€");
        } else {
            System.out.println("Aucun produit trouvé avec le nom : " + nom);
        }
    }
    
    /**
     * Recherche un produit par son nom (recherche partielle, insensible à la casse)
     */
    public static int rechercherProduit(String nom) {
        for (int i = 0; i < nombreProduits; i++) {
            if (nomsProduits[i].toLowerCase().contains(nom.toLowerCase())) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Calcule et affiche la valeur totale du stock
     */
    public static void calculerValeurStock() {
        if (nombreProduits == 0) {
            System.out.println("Aucun produit en stock. Valeur totale : 0.00€");
            return;
        }
        
        double valeurTotale = 0.0;
        
        for (int i = 0; i < nombreProduits; i++) {
            valeurTotale += quantites[i] * prix[i];
        }
        
        System.out.println("RÉSUMÉ DU STOCK :");
        System.out.println("=================");
        System.out.println("Nombre de produits différents : " + nombreProduits);
        
        int quantiteTotale = 0;
        for (int i = 0; i < nombreProduits; i++) {
            quantiteTotale += quantites[i];
        }
        System.out.println("Quantité totale d'articles : " + quantiteTotale);
        System.out.printf("Valeur totale du stock : %.2f€%n", valeurTotale);
    }
    
    /**
     * Méthode utilitaire pour trouver l'index d'un produit par son code
     */
    private static int trouverIndexParCode(int code) {
        for (int i = 0; i < nombreProduits; i++) {
            if (codesProduits[i] == code) {
                return i;
            }
        }
        return -1;
    }
}