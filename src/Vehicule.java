public abstract class Vehicule {
    private String marque;
    private String modele;
    protected int vitesseMax;
    private static int nbVehicules = 0; // compteur statique

    // Constructeur par defaut
    public Vehicule() {
        this.marque = "Unknown";
        this.modele = "Unknown";
        this.vitesseMax = 0;
        nbVehicules++;
    }

    // Constructeur paramétré
    public Vehicule(String marque, String modele, int vitesseMax) {
        this.marque = marque;
        this.modele = modele;
        this.vitesseMax = vitesseMax;
        nbVehicules++;
    }

    // Getters et setters
    public String getMarque() {
        return marque;
    }
    public void setMarque(String marque) {
        this.marque = marque;
    }
    public String getModele() {
        return modele;
    }
    public void setModele(String modele) {
        this.modele = modele;
    }
    public int getVitesseMax() {
        return vitesseMax;
    }
    public void setVitesseMax(int vitesseMax) {
        this.vitesseMax = vitesseMax;
    }

    // Méthodes
    public void afficherInfos() {
        System.out.println("marque: " + marque + " modele: " + modele + " vitesse max: " + vitesseMax);
    }

    // Méthode abstraite : devra être redéfinie dans les sous classes
    public abstract void demarrer();

    public void rouler() {
        System.out.println("Le véhicule roule");
    }

    public static void afficherNbVehicules() {
        System.out.println("Nombre total de  véhicules créés : " + nbVehicules);
    }
}
