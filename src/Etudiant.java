public class Etudiant extends Personne {

    private String filiere;

    public static int compteur = 0;

    public Etudiant(String nom, String prenom, int age, String filiere) {
        super(nom, prenom, age);
        this.filiere = filiere;
        compteur++;

    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }

    @Override
    public void sePointer() {
        System.out.println("Avec sa carte");
    }

    @Override
    public String toString() {
        return "Etudiant{" +
                 this.nom + ", filiere='" + filiere + '\'' +
                '}';
    }
}
