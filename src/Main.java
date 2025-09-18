import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

// Création des véhicules
        Voiture v1 = new Voiture("Alfa Roméo", "159", 242, 5);
        Moto m1 = new Moto("Ducati", "Monster", 210, 696);
        Camion c1 = new Camion("Volvo", "FH16", 140, 25);
        Bus b1 = new Bus("Mercedes", "Citaro", 100, 40);

        // Utilisation d'un constructeur surchargé
        Voiture v2 = new Voiture("Renault", "Clio");

        // Liste polymorphe
        List<Vehicule> garage = new ArrayList<>();
        garage.add(v1);
        garage.add(m1);
        garage.add(c1);
        garage.add(b1);
        garage.add(v2);

        // Parcours polymorphe
        System.out.println("\n--- Affichage des infos ---");
        for (Vehicule v : garage) {
            v.afficherInfos();
            v.demarrer();
            v.rouler();
            System.out.println();
        }

        // Méthodes spécifiques (instanceof + cast)
        System.out.println("\n--- Méthodes spécifiques ---");
        for (Vehicule v : garage) {
            if (v instanceof Voiture) {
                ((Voiture) v).klaxonner();
            } else if (v instanceof Moto) {
                ((Moto) v).faireWheeling();
            } else if (v instanceof Bus) {
                ((Bus) v).prendrePassagers(5);
            }
        }

        // Nombre total de véhicules créés
        System.out.println("\n--- Statique ---");
        Vehicule.afficherNbVehicules();
    }
}