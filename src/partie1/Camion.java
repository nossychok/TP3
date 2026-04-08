package partie1;
public class Camion extends Vehicule {
    private double chargeMax;
    public Camion(String immatriculation, String marque, double chargeMax) {
        super(immatriculation, marque);
        this.chargeMax = chargeMax;
    }
    public void stationner() {
        System.out.println("Le camion se gare dans une zone pour véhicules lourds.");
    }
    public void afficher() {
        super.afficher(); // afficher les infos de Vehicule
        System.out.println("Charge maximale : " + chargeMax);
    }
}
