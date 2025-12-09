package repository.impl;

import entity.Assurance;
import repository.IAssurance;

import java.util.List;

public class AssuranceNoSqlRepository  implements IAssurance {

    @Override
    public List<Assurance> getAssurances() {
        return List.of();
    }

    @Override
    public void insertAssurance(Assurance assurance) {

    }

    @Override
    public void deleteAssurance(int id) {

    }

    @Override
    public Assurance getAssurance(int id) {
        return null;
    }

    @Override
    public void updateAssurance(Assurance assurance) {

    }
}
