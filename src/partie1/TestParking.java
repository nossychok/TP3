package partie1;

public class TestParking {
    public static void main(String[] args) {
        Vehicule[] v = new Vehicule[4];
        v[0] = new Voiture("123A", "Toyota");
        v[1] = new Voiture("456B", "Renault");
        v[2] = new Moto("789C", "scoda", true);
        v[3] = new Camion("101D", "Volvo", 12000);
        for (Vehicule veh : v) {
            veh.stationner();
            veh.afficher();
        }
        for (Vehicule veh : v) {
            if (veh instanceof Voiture) {
                veh.afficher();
            }
        }
        Vehicule x = new Moto("11C22", "Yamaha", true);
        if (x instanceof Voiture) {
            Voiture v1 = (Voiture) x;
            System.out.println("Downcasting réussi !");
        } else {
            System.out.println("Erreur : casting impossible !");
        }
    }
}
