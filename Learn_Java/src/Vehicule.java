abstract class Vehicule {
    String nom;
    String marque;
    Vehicule(String n, String m) {
        nom = n;
        marque = m;

    }
    abstract void display();
    void afficher() {
        System.out.println("Nom : " + nom + " Marque : " + marque);
    }
}
