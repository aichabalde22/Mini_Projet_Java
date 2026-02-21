package sn.aissatoubalde.l2gl.app.model;


public class Note {

    private Etudiant etudiant;
    private Module module;
    private double valeur;

    @Override
    public String toString(){
        return "Note{Matricule etudiant = " + etudiant.getMatricule() + ", Code module= " + module.getCode() + ", Points obtenus = " + points() + "}";
    }

    public Note(Etudiant e, Module m, double valeur){
        if (e == null || m == null){
            throw new IllegalArgumentException("La note conserne un etudiant et un module");

        }
        this.etudiant=e;
        this.module=m;
        setValeur(valeur);
    }
    public void setValeur(double valeur){
        if (valeur<0 || valeur>20){
            throw new IllegalArgumentException("La note doit etre compris entre 0 et 20");
        }
        this.valeur=valeur;
    }

    public Etudiant getEtudiant(){
        return etudiant;
    }
    public Module getModule(){
        return module;
    }
    public double getValeur(){
        return valeur;
    }
    public double points(){
        return valeur*module.getCoeff();
    }

    public void afficherPoint(){
        System.out.println("Nom et matricule de l'etudiant : " +  etudiant.getNom() + " " + etudiant.getMatricule() );
        System.out.println("Code et Libelle du module : " +  module.getCode() + " " + module.getLibelle() );
        System.out.println("Note obtenue: " +  getValeur() );
        System.out.println("Point obtenus: " +  points() );


    }
}
