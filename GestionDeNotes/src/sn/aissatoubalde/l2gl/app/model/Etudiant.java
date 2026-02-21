package sn.aissatoubalde.l2gl.app.model;

public class Etudiant {
    private static int compteur = 0;

    private final String matricule;

    private String nom;

    public String getMatricule(){
        return matricule;
    }
    public String getNom(){
        return nom;
    }

    @Override
    public String toString(){
        return "Etudiant{Matricule= " + matricule + ", nom= " + nom + "}";
    }
    public static int getCompteur(){
        return compteur;
    }

    public void setNom(String nom){
        if(nom==null  || nom.isBlank()){
            throw new IllegalArgumentException("Le nom ne peut pas etre vide");
        }
        this.nom=nom;
    }
    public Etudiant(String matricule, String nom){
        if(matricule==null  || matricule.isBlank()){
            throw new IllegalArgumentException("Le matricule ne peut pas etre vide");
        }
        this.matricule=matricule;

        setNom(nom);
        compteur++;

    }
    public Etudiant(String matricule){
        this(matricule,"Inconnu");
    }

    public void afficher(){
        System.out.println("Le nom de l'etudiant avec le matricule  " + getMatricule() + " est : " +getNom());
    }


}
