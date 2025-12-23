import java.util.Scanner;
//etude de limplentation de la classe
class Addition implements Calcul{
    int a,b;
    Scanner sc=new Scanner(System.in);
    public void view(){
        System.out.print("Enter a number: ");
        a=sc.nextInt();
        System.out.print("Enter b number: ");
        b=sc.nextInt();
    }
    public void addition( ) {

      int somme = a+b;
        System.out.println("Addition :"+somme);
    }
    public void subtraction() {
        int soustraction = a-b;
        System.out.println("Subtraction :"+soustraction);
    }
    public void division() {
        int somme = a/b;
        System.out.println("Division :"+somme);
    }

    @Override
    public void multiplication() {
        int somme = a*b;
        System.out.println("Multiplication :"+somme);

    }

}
