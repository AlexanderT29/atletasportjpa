package it.prova.atletasport.dao;

import it.prova.atletasport.model.Sport;

import java.util.List;

public interface SportDAO extends IBaseDAO<Sport>{

    public void scollegaSportDaAtleta(Sport sport) throws Exception;

    public List<Sport> trovaAnomaliaDataFineMinoreDataIni() throws Exception;
}
