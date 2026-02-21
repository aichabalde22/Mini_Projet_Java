package sn.aissatoubalde.l2gl.app;
import sn.aissatoubalde.l2gl.app.model.Etudiant;
import sn.aissatoubalde.l2gl.app.model.Module;
import sn.aissatoubalde.l2gl.app.model.Note;


public class Main {
        public static void main(String[] args) {
            System.out.println("TD2 OK - Java fonctionne");

        Etudiant e1= new Etudiant ("Etu5499","Ndiaye");
        Etudiant e2= new Etudiant ("Etu5500");
        e1.afficher();
        e2.afficher();

        Module m1=new Module("M20","Maths",3.0);
        Module m2=new Module("M21","Algo");
        m1.afficher();
        m2.afficher();

        Note n1=new Note(e1,m1,18);
        n1.afficherPoint();

        //Note n2=new Note(e1,m1,25);
        //n2.afficherPoint();
                Etudiant e3=new Etudiant ("2026-001", "Awa");

                Module m3=new Module("M22", "Programmation Java", 2.0);

                Note n3=new Note (e3,m3, 17.5);

                System.out.println(e3);
                System.out.println(m3);
                System.out.println(n3);

                System.out.println("BILAN TD2: Etudiants créés: " + Etudiant.getCompteur() + ",  Dernière note: " +  n3.getValeur() + "/20, Points (coeff): " + n3.points());




        }
}
