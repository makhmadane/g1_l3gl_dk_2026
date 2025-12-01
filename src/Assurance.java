public abstract class Assurance {

    protected String numero;
    protected String nomClient;
    protected double montant;

    private static  int compteur = 0;

    public Assurance(String nomClient, double montant) {
        this.nomClient = nomClient;
        this.montant = montant;
        this.numero = generateNumero();
    }

    private String generateNumero(){
        return String.format("ASS%04d", compteur++);
    }

    public  double calculerCoutTotal(int nbAnnees){
        return nbAnnees * calculerPrime();
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public static int getCompteur() {
        return compteur;
    }

    public static void setCompteur(int compteur) {
        Assurance.compteur = compteur;
    }

    public abstract double calculerPrime();
    public abstract String getTypeAssurance();

    public static int getNombreContrats(){
        return compteur;
    }

    @Override
    public String toString() {
        return "Assurance{" +
                "numero='" + numero + '\'' +
                ", nomClient='" + nomClient + '\'' +
                ", montant=" + montant +
                '}';
    }
}
