import entity.Assurance;

public class GestionnaireAssurance {

    public void afficherInfos(Assurance a){
        System.out.println(a);
    }

    public void afficherInfos(Assurance[] assurances){
        for (Assurance a : assurances){
            afficherInfos(a);
        }
    }

    public void afficherInfos(Assurance[] assurances, String typeFiltre){
        for (Assurance a : assurances){
            if(typeFiltre.equalsIgnoreCase(a.getTypeAssurance())){
                afficherInfos(a);
            }
        }
    }

}
