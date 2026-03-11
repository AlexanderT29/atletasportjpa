package it.prova.atletasport.dao;

import it.prova.atletasport.model.Atleta;
import it.prova.atletasport.model.Sport;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class AtletaDAOImpl implements AtletaDAO{

    private EntityManager entityManager;

    @Override
    public void setEntityManager(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Atleta> list() throws Exception {
        return entityManager.createQuery("from Atleta", Atleta.class).getResultList();
    }

    @Override
    public Atleta get(Long id) throws Exception {
        return entityManager.find(Atleta.class, id);
    }

    @Override
    public void insert(Atleta o) throws Exception {
        if(o == null){
            throw new Exception("Problema valore input");
        }

        entityManager.persist(o);
    }

    @Override
    public void update(Atleta o) throws Exception {
        if(o == null){
            throw new Exception("Problema valore input");
        }

        o = entityManager.merge(o);
    }

    public void scollegaAtletaDaSport(Atleta atleta) throws Exception{
        if(atleta == null){
            throw new Exception("Atleta non valido");
        }
        entityManager.createNativeQuery("DELETE FROM atleta_sport WHERE atleta_id = :idParam")
                .setParameter("idParam", atleta.getId())
                .executeUpdate();
    }

    @Override
    public void delete(Atleta o) throws Exception {
        if(o == null){
            throw new Exception("Problema valore input");
        }
        entityManager.remove(entityManager.merge(o));
    }

    public int sommaNumeroMedaglieSportFiniti() throws Exception{
        TypedQuery<Long> query = entityManager.createQuery("SELECT SUM(a.numeroMedaglieVinte) FROM Atleta a JOIN a.sport sp WHERE sp.datafine < CURRENT_DATE", Long.class);

        Long result = query.getSingleResult();

        return result != null ? result.intValue() : 0;
    }


}
