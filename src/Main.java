import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        /*Personne personne = new Personne();
        personne.setNom("DIOP");
        personne.setPrenom("Daniel");
        personne.setAge(61);
        System.out.println(personne);;


        Personne personne2 = new Personne("DIOP", "Daniel",31);
        System.out.println( personne2.toString());*/

        Personne etudiant = new Etudiant("DIOP","Daniel",12,"GL");

        List<Personne> personnes = new ArrayList<Personne>();
        personnes.add(etudiant);



        etudiant.sePointer();

        System.out.println(((Etudiant)(etudiant)));


    }
}