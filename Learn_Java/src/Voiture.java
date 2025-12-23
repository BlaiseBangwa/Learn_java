class Voiture extends Vehicule implements AutoCloseable {


    Voiture(String n, String m) {
        super(n, m);
    }

    @Override
    void display() {
     System.out.println("Voiture demarrer !!");
    }

    void afficher() {
        System.out.println("Nom : " + nom + " Marque : " + marque);
    }

    @Override
    public void close() throws Exception {
        System.out.println("Voiture est etteind !!");
        close();
    }
}
