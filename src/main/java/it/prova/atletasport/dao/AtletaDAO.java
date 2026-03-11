package it.prova.atletasport.dao;

import it.prova.atletasport.model.Atleta;

public interface AtletaDAO extends IBaseDAO<Atleta>{
    public void scollegaAtletaDaSport(Atleta atleta) throws Exception;

    public int sommaNumeroMedaglieSportFiniti() throws Exception;
}
