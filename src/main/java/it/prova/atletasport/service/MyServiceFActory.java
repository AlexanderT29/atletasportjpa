package it.prova.atletasport.service;

import it.prova.atletasport.dao.MyDAOFactory;

public class MyServiceFActory {

    private static AtletaService ATLETA_SERVICE_INSTANCE = null;
    private static SportService SPORT_SERVICE_INSTANCE = null;

    public static AtletaService getAtletaServiceInstance(){
        if(ATLETA_SERVICE_INSTANCE == null){
            ATLETA_SERVICE_INSTANCE = new AtletaServiceImpl();
        }
        ATLETA_SERVICE_INSTANCE.setAtletaDAO(MyDAOFactory.getAtletaDaoInstance());
        ATLETA_SERVICE_INSTANCE.setSportDAO(MyDAOFactory.getSportDaoInstance());
        return ATLETA_SERVICE_INSTANCE;
    }

    public static SportService getSportServiceInstance(){
        if(SPORT_SERVICE_INSTANCE == null){
            SPORT_SERVICE_INSTANCE = new SportServiceImpl();
        }
        SPORT_SERVICE_INSTANCE.setSportDAO(MyDAOFactory.getSportDaoInstance());
        SPORT_SERVICE_INSTANCE.setAtletaDAO(MyDAOFactory.getAtletaDaoInstance());
        return SPORT_SERVICE_INSTANCE;
    }
}
