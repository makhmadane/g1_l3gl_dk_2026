package sn.repository.impl;



import jakarta.persistence.EntityManager;
import sn.entity.Assurance;
import sn.repository.ICrud;
import sn.utils.JPAUtil;

import java.util.List;

public class AssuranceRepository implements ICrud<Assurance> {

    private EntityManager entityManager;

    public AssuranceRepository() {
        this.entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
    }

    @Override
    public List<Assurance> getAll() {
        List<Assurance> assurances ;

        entityManager.getTransaction().begin();
        assurances = entityManager.createQuery("FROM Assurance").getResultList();       //JPQL

       return assurances;
    }

    @Override
    public void insert(Assurance assurance) {
        this.entityManager.getTransaction().begin(); //demarrer la transaction
        this.entityManager.persist(assurance);
        this.entityManager.getTransaction().commit(); //save la transaction
    }

    @Override
    public void delete(int id) {
       this.entityManager.getTransaction().begin();
        entityManager.remove(get(id));
        this.entityManager.getTransaction().commit();
    }

    @Override
    public Assurance get(int id) {
       return  entityManager.find(Assurance.class, id);
    }

    @Override
    public void update(Assurance assurance) {
        entityManager.getTransaction().begin();
        entityManager.merge(assurance);
        entityManager.getTransaction().commit();
    }

}
