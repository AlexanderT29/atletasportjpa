package it.prova.atletasport.service;

import it.prova.atletasport.dao.AtletaDAO;
import it.prova.atletasport.dao.SportDAO;
import it.prova.atletasport.model.Atleta;
import it.prova.atletasport.model.Sport;

import java.util.List;

public interface AtletaService {

    public void setAtletaDAO(AtletaDAO atletaDAO);

    public void setSportDAO(SportDAO sportDAO);

    public int sommaNumeroMedaglieSportFiniti() throws Exception;

    public void scollegaAtletaDaSport(Atleta atletaInput, Sport sportInput) throws Exception;

    public List<Atleta> list() throws Exception;

    public Atleta get(Long id) throws Exception;

    public void update(Atleta o) throws Exception;

    public void insert(Atleta o) throws Exception;

    public void delete(Atleta o) throws Exception;
}
