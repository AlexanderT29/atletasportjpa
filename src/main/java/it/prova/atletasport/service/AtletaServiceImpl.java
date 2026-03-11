package it.prova.atletasport.service;

import it.prova.atletasport.dao.AtletaDAO;
import it.prova.atletasport.dao.EntityManagerUtil;
import it.prova.atletasport.dao.SportDAO;
import it.prova.atletasport.model.Atleta;
import it.prova.atletasport.model.Sport;

import javax.persistence.EntityManager;
import java.util.List;

public class AtletaServiceImpl implements AtletaService{

    private AtletaDAO atletaDAO;
    private SportDAO sportDAO;



    public AtletaDAO getAtletaDAO() {
        return atletaDAO;
    }

    public SportDAO getSportDAO() {
        return sportDAO;
    }

    public void setSportDAO(SportDAO sportDAO) {
        this.sportDAO = sportDAO;
    }

    @Override
    public List<Atleta> list() throws Exception {
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try{
            atletaDAO.setEntityManager(entityManager);

            return atletaDAO.list();

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public Atleta get(Long id) throws Exception {
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {
            // uso l'injection per il dao
            atletaDAO.setEntityManager(entityManager);

            // eseguo quello che realmente devo fare
            return atletaDAO.get(id);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public void insert(Atleta o) throws Exception {
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {
            // questo è come il MyConnection.getConnection()
            entityManager.getTransaction().begin();

            // uso l'injection per il dao
            atletaDAO.setEntityManager(entityManager);

            // eseguo quello che realmente devo fare
            atletaDAO.insert(o);

            entityManager.getTransaction().commit();
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public void update(Atleta o) throws Exception {
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {
            // questo è come il MyConnection.getConnection()
            entityManager.getTransaction().begin();
            // uso l'injection per il dao
            atletaDAO.setEntityManager(entityManager);
            // eseguo quello che realmente devo fare
            atletaDAO.update(o);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public void delete(Atleta o) throws Exception {
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try{
            entityManager.getTransaction().begin();

            atletaDAO.setEntityManager(entityManager);

            atletaDAO.scollegaAtletaDaSport(o);

            Atleta atletaToRemove = atletaDAO.get(o.getId());

            atletaDAO.delete(o);

            entityManager.getTransaction().commit();
        } catch (Exception e){
            e.printStackTrace();
            entityManager.getTransaction().rollback();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    public void setAtletaDAO(AtletaDAO atletaDAO) {
        this.atletaDAO = atletaDAO;
    }



    public void scollegaAtletaDaSport(Atleta atletaInput, Sport sportInput) throws Exception{
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {
            // questo è come il MyConnection.getConnection()
            entityManager.getTransaction().begin();

            // uso l'injection per il dao
            atletaDAO.setEntityManager(entityManager);
            sportDAO.setEntityManager(entityManager);

            // carico nella sessione di hibernate i due oggetti
            // così jpa capisce che se è già presente quel ruolo non deve essere inserito
            Atleta atleta = atletaDAO.get(atletaInput.getId());
            Sport sport = sportDAO.get(sportInput.getId());

            atleta.getSport().remove(sport);
            // l'update non viene richiamato a mano in quanto
            // risulta automatico, infatti il contesto di persistenza
            // rileva che utenteEsistente ora è dirty vale a dire che una sua
            // proprieta ha subito una modifica (vale anche per i Set ovviamente)

            entityManager.getTransaction().commit();
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    public int sommaNumeroMedaglieSportFiniti() throws Exception{
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try{
            atletaDAO.setEntityManager(entityManager);

            return atletaDAO.sommaNumeroMedaglieSportFiniti();

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }
}
