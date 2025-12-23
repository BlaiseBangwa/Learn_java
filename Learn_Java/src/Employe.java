public class Employe implements Comparable<Employe>,Runnable{


    String nom;
    String matricule;
    int Age;

    Employe(String nom, String matricule, int Age) {
        this.nom = nom;
        this.matricule = matricule;
        this.Age = Age;

        System.out.println("Employe " + nom + " " + matricule + " " + Age);
    }
    String getNom() {
        return nom;
    }
    String getMatricule() {
        return matricule;
    }
    int getAge() {
        return Age;
    }

    @Override
    public int compareTo(Employe e) {

        return this.getMatricule().compareTo(e.getMatricule());
    }
    @Override
    public void run() {
        System.out.println("Tache executee");
    }
}
