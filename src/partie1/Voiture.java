package partie1;

  public class Voiture extends Vehicule{	
	  
  public Voiture(String matricule, String marque) {
		super(matricule, marque);
		// TODO Auto-generated constructor stub
	}

  private int nbPortes;
  public void stationner() { 
	  System.out.println("La voiture se gare dans une place standard");
  }
  
  public void afficher() {
      super.afficher();
      System.out.println("Nombre de portes : " + nbPortes);
  }
}
