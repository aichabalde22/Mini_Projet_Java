package sn.aissatoubalde.l2gl.app.model;

public class Module {

    private String code;
    private String libelle;
    private double coefficient;

    public Module(String code, String libelle, double coefficient){
        if(code.isBlank() || libelle.isBlank() || coefficient<=0){
            throw new IllegalArgumentException("Le code ou le libelle ne peut pas etre vide, le coefficient doit etre superieur a 0");
        }
        this.code=code;
        this.libelle=libelle;
        this.coefficient=coefficient;
    }
    public Module(String code, String libelle){
        this(code,libelle,1.0);
    }
    public String getCode(){
        return code;
    }
    public String getLibelle(){
        return libelle;
    }
    public double getCoeff(){
        return coefficient;
    }
    @Override
    public String toString(){
        return "Module{Code= " + code + ", Libelle= " + libelle + ", Coefficient= " + coefficient + "}";
    }

    public void afficher(){
        System.out.println("Le code du module est: " +  getCode() );
        System.out.println("Son libelle est: " +  getLibelle() );
        System.out.println("Son Coefficient: " +  getCoeff() );

    }
}
