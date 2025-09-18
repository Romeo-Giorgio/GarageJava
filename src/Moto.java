public class Moto extends Vehicule {
    public int cylindree;

    public Moto(String marque, String modele, int vitesseMax, int cylindree) {
        super(marque, modele, vitesseMax);
        this.cylindree = cylindree;
    }

    public int getCylindree() {
        return cylindree;
    }

    public void setCylindree(int cylindree) {
        this.cylindree = cylindree;
    }

    @Override
    public void demarrer() {
        System.out.println("La moto démarre avec le bouton électrique.");
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Cylindree : " + cylindree + "cm³");
    }

    public void faireWheeling() {
        System.out.println("La moto fait un wheeling");
    }
}

