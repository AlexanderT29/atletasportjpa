package it.prova.atletasport.dao;

import it.prova.atletasport.model.Atleta;
import it.prova.atletasport.model.Sport;

import javax.persistence.EntityManager;
import java.util.List;

public class SportDAOImpl implements SportDAO{

    private EntityManager entityManager;

    public void setEntityManager(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Sport> list() throws Exception {
        return entityManager.createQuery("FROM Sport", Sport.class).getResultList();
    }

    @Override
    public Sport get(Long id) throws Exception {
        return entityManager.find(Sport.class, id);
    }

    @Override
    public void insert(Sport o) throws Exception {
        if(o == null){
            throw new Exception("Problema valore input");
        }

        entityManager.persist(o);
    }

    @Override
    public void update(Sport o) throws Exception {
        if(o == null){
            throw new Exception("Problema valore input");
        }

        o = entityManager.merge(o);
    }

    public void scollegaSportDaAtleta(Sport sport) throws Exception{
        if(sport == null){
            throw new Exception("Atleta non valido");
        }
        entityManager.createNativeQuery("DELETE FROM atleta_sport WHERE sport_id = :idParam")
                .setParameter("idParam", sport.getId())
                .executeUpdate();
    }

    @Override
    public void delete(Sport o) throws Exception {
        if(o == null){
            throw new Exception("Input non valido");
        }
        entityManager.remove(entityManager.merge(o));
    }

    public List<Sport> trovaAnomaliaDataFineMinoreDataIni() throws Exception{
        return entityManager.createQuery("FROM Sport WHERE datafine < datainizio", Sport.class).getResultList();
    }
}
