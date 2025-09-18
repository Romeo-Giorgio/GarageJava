public class Bus extends Vehicule {
    private int nbPassagers;

    public Bus(String marque, String modele, int vitesseMax, int nbPassagers) {
        super(marque, modele, vitesseMax);
        this.nbPassagers = nbPassagers;
    }

    public int getNbPassagers() {
        return nbPassagers;
    }

    public void setNbPassagers(int nbPassagers) {
        this.nbPassagers = nbPassagers;
    }

    @Override
    public void demarrer() {
        System.out.println("Le bus démarre doucement.");
    }

    @Override
    public void rouler() {
        System.out.println("Le bus transporte des passagers.");
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println(" → Nombre de passagers : " + nbPassagers);
    }

    public void prendrePassagers(int n) {
        nbPassagers += n;
        System.out.println("Le bus prend " + n + " passagers. Total : " + nbPassagers);
    }
}
