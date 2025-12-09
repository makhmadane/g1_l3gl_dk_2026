import entity.Assurance;
import repository.impl.AssuranceNoSqlRepository;
import repository.IAssurance;
import repository.impl.AssuranceRepository;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        AssuranceRepository assuranceRepository = new AssuranceRepository();

        //assuranceRepository.insertAssurance(new Assurance("Moulaye",10000000));


        /*List<Assurance> assurances = assuranceRepository.getAssurances();
        for (Assurance assurance : assurances) {
            System.out.println(assurance);
        }*/

        Assurance assurance =   assuranceRepository.getAssurance(1);

        assurance.setMontant(20000001);
        assurance.setNomClient("DIOP");
        assuranceRepository.updateAssurance(assurance);
    }
}