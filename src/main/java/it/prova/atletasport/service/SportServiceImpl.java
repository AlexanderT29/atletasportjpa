package it.prova.atletasport.service;


import it.prova.atletasport.dao.AtletaDAO;
import it.prova.atletasport.dao.EntityManagerUtil;
import it.prova.atletasport.dao.SportDAO;
import it.prova.atletasport.model.Atleta;
import it.prova.atletasport.model.Sport;


import javax.persistence.EntityManager;
import java.util.List;

public class SportServiceImpl implements SportService{
    private SportDAO sportDAO;
    private AtletaDAO atletaDAO;

    public AtletaDAO getAtletaDAO() {
        return atletaDAO;
    }

    public void setAtletaDAO(AtletaDAO atletaDAO) {
        this.atletaDAO = atletaDAO;
    }

    public SportDAO getSportDAO() {
        return sportDAO;
    }

    public void setSportDAO(SportDAO sportDAO) {
        this.sportDAO = sportDAO;
    }

    @Override
    public List<Sport> list() throws Exception {
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try{
            sportDAO.setEntityManager(entityManager);

            return sportDAO.list();

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public Sport get(Long id) throws Exception {
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {
            // uso l'injection per il dao
            sportDAO.setEntityManager(entityManager);

            // eseguo quello che realmente devo fare
            return sportDAO.get(id);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    @Override
    public void insert(Sport o) throws Exception {
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {
            // questo è come il MyConnection.getConnection()
            entityManager.getTransaction().begin();

            // uso l'injection per il dao
            sportDAO.setEntityManager(entityManager);

            // eseguo quello che realmente devo fare
            sportDAO.insert(o);

            entityManager.getTransaction().commit();
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public void update(Sport o) throws Exception {
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {
            // questo è come il MyConnection.getConnection()
            entityManager.getTransaction().begin();
            // uso l'injection per il dao
            sportDAO.setEntityManager(entityManager);
            // eseguo quello che realmente devo fare
            sportDAO.update(o);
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
    public void delete(Sport o) throws Exception {
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try{
            entityManager.getTransaction().begin();

            sportDAO.setEntityManager(entityManager);

            sportDAO.scollegaSportDaAtleta(o);


            sportDAO.delete(o);

            entityManager.getTransaction().commit();
        } catch (Exception e){
            e.printStackTrace();
            entityManager.getTransaction().rollback();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

    public void aggiungiSport(Atleta atleta, Sport sport) throws Exception{
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try {
            // questo è come il MyConnection.getConnection()
            entityManager.getTransaction().begin();

            // uso l'injection per il dao
            atletaDAO.setEntityManager(entityManager);

            // 'attacco' alla sessione di hibernate i due oggetti
            // così jpa capisce che se è già presente quel ruolo non deve essere inserito
            atleta = entityManager.merge(atleta);
            sport = entityManager.merge(sport);

            atleta.getSport().add(sport);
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

    public List<Sport> trovaAnomaliaDataFineMinDataInizio() throws Exception{
        EntityManager entityManager = EntityManagerUtil.getEntityManager();

        try{
            sportDAO.setEntityManager(entityManager);

            return sportDAO.trovaAnomaliaDataFineMinoreDataIni();

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            EntityManagerUtil.closeEntityManager(entityManager);
        }
    }

}
