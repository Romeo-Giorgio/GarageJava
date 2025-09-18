public class Voiture extends Vehicule {

    private int nbPortes;

    public Voiture(String marque, String modele, int vitesseMax, int nbPortes) {
        super(marque, modele, vitesseMax);
        this.nbPortes = nbPortes;
    }

    // Constructeur surchargé
    public Voiture(String marque, String modele) {
        super(marque, modele, 180); // vitesse par défaut
        this.nbPortes = 4;          // valeur par défaut
    }

    public int getNbPortes() {
        return nbPortes;
    }

    public void setNbPortes(int nbPortes) {
        this.nbPortes = nbPortes;
    }

    @Override
    public void demarrer() {
        System.out.println("La voiture démarre en tournant la clé");
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Nombre de portes : " + nbPortes);
    }

    public void klaxonner(){
        System.out.println("La voiture klaxonne : Pouet pouet !");
    }

}
