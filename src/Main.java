// Manipulation de fichier, lecture du contenu et gestion des erreurs liées à l’absence du fichier
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Vérifie qu'un fichier est passé en argument
        if (args.length == 0) {
            System.out.println("Veuillez fournir un fichier en argument.");
            return;
        }

        // Récupère le nom du fichier
        String nomFichier = args[0];

        // Compteur de mots
        int totalMots = 0;

        try {
            File file = new File(nomFichier);

            // Lecture du fichier
            try (Scanner scanner = new Scanner(file)) {

                // Lecture ligne par ligne en supprimant les espaces inutiles
                while (scanner.hasNextLine()) {
                    String ligneTexte = scanner.nextLine().trim();

                    // Ignore les lignes vides et découpe en mots
                    if (!ligneTexte.isEmpty()) {
                        String[] mots = ligneTexte.split("[\\s\\p{Punct}]+");

                        // Parcourt chaque mot
                        for (String mot : mots) {
                            if (!mot.isEmpty()) {
                                totalMots++;
                            }
                        }
                    }
                }
            }

            // Affiche le résultat final
            System.out.println("Nombre total de mots : " + totalMots);

        } catch (FileNotFoundException e) {
            // Vérifie si le fichier existe
            System.out.println("Fichier introuvable : " + nomFichier);
        }
    }
}