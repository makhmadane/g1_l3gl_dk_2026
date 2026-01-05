package sn.repository.impl;



import sn.entity.TypeAssurance;
import sn.repository.ICrud;

import java.util.List;

public class TypeAssuranceRepository implements ICrud<TypeAssurance> {
    @Override
    public List<TypeAssurance> getAll() {
        return List.of();
    }

    @Override
    public void insert(TypeAssurance typeAssurance) {

    }

    @Override
    public void delete(int id) {

    }

    @Override
    public TypeAssurance get(int id) {
        return null;
    }

    @Override
    public void update(TypeAssurance typeAssurance) {

    }
}
