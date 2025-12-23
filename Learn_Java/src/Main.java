
public class Main {
    public static void main(String[] args) {
        //instatiation interface Calcule
      Calcul monC = new Addition();
      monC.view();
      monC.addition();
      monC.division();
      monC.multiplication();
      monC.subtraction();
      //instatiation Vehicule classe abstraite
        Vehicule MonVehicule = new Voiture("TX","holland");
        MonVehicule.afficher();
        MonVehicule.display();

        Employe emp = new Employe("Blaise","BDE£$%",23);
        Employe e = new Employe("ann","ele45",45);

        Thread t = new Thread(emp);
        t.start();

    }
}