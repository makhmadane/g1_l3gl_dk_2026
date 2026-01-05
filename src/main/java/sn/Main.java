package sn;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import sn.entity.Assurance;
import sn.entity.TypeAssurance;
import sn.repository.impl.AssuranceRepository;
import sn.utils.JPAUtil;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AssuranceRepository assuranceRepository = new AssuranceRepository();
        /*for (int i = 0; i < 10; i++) {
            assuranceRepository.insert(new Assurance("AMADOU DIOP", 1000000));
        }*/

        //assuranceRepository.delete(2);
        //System.out.println(assuranceRepository.get(1).toString());

       // assuranceRepository.getAll().forEach(System.out::println);

       Assurance assurance =  assuranceRepository.get(7);
       assurance.setMontant(500000);
       assurance.setNomClient("AWA BA");
       assuranceRepository.update(assurance);

    }
}