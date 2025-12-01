//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Assurance[] assurances = new Assurance[4];

        AssuranceAuto assuranceAuto = new AssuranceAuto(
                "Moussa DIOP",
                100000,
                "AD124DK",
                5,
                10
        );

        AssuranceAuto assuranceAuto2 = new AssuranceAuto(
                "Fatou DIOP",
                200000,
                "AD154DK",
                5,
                10
        );

        AssuranceHabitat assuranceHabitat = new AssuranceHabitat(
                "Moussa DIOP",
                100000,
                "DAKAR",
                250,
                true
        );
        AssuranceHabitat assuranceHabitat2 = new AssuranceHabitat(
                "Awa FALL",
                100000,
                "THIES",
                250,
                false
        );
    assurances[0] = assuranceAuto;
    assurances[1] = assuranceAuto2;
    assurances[2] = assuranceHabitat;
    assurances[3] = assuranceHabitat2;

    GestionnaireAssurance gestionnaireAssurance = new GestionnaireAssurance();
    gestionnaireAssurance.afficherInfos(assurances, AssuranceEnum.habitat.label);


    }
}