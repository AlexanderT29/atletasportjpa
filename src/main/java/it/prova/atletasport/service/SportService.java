package it.prova.atletasport.service;

import it.prova.atletasport.dao.AtletaDAO;
import it.prova.atletasport.dao.SportDAO;
import it.prova.atletasport.model.Atleta;
import it.prova.atletasport.model.Sport;

import java.util.List;

public interface SportService {

    public void aggiungiSport(Atleta atleta, Sport sport) throws Exception;

    public List<Sport> trovaAnomaliaDataFineMinDataInizio() throws Exception;

    public void setSportDAO(SportDAO sportDAO);

    public void setAtletaDAO(AtletaDAO atletaDAO);

    public List<Sport> list() throws Exception;

    public Sport get(Long id) throws Exception;

    public void update(Sport o) throws Exception;

    public void insert(Sport o) throws Exception;

    public void delete(Sport o) throws Exception;
}
