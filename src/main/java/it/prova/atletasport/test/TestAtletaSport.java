package it.prova.atletasport.test;

import it.prova.atletasport.dao.EntityManagerUtil;
import it.prova.atletasport.dao.SportDAO;
import it.prova.atletasport.model.Atleta;
import it.prova.atletasport.model.Sport;
import it.prova.atletasport.model.TipoSport;
import it.prova.atletasport.service.AtletaService;
import it.prova.atletasport.service.MyServiceFActory;
import it.prova.atletasport.service.SportService;

import java.time.LocalDate;
import java.util.List;

public class TestAtletaSport {

    public static void main(String[] args){

        AtletaService atletaServiceInstance = MyServiceFActory.getAtletaServiceInstance();
        SportService sportServiceInstance = MyServiceFActory.getSportServiceInstance();

        try{

            testInserisciSport(sportServiceInstance);
            System.out.println("Nella tabella Sport sono presenti " + sportServiceInstance.list().size() + " elementi");

            testInserisciAtleta(atletaServiceInstance);
            System.out.println("Nella tabella Atleta sono presenti " + sportServiceInstance.list().size() + " elementi");

            testAssegnaSportAdAtleta(atletaServiceInstance, sportServiceInstance);
            System.out.println("Nella tabella Atleta sono presenti " + sportServiceInstance.list().size() + " elementi");

            testScollegaAtletaDaSport(atletaServiceInstance, sportServiceInstance);
            System.out.println("Nella tabella Atleta sono presenti " + sportServiceInstance.list().size() + " elementi");

            testAggiornaSport(sportServiceInstance);

            testAggiornaAtleta(atletaServiceInstance);

            testRimuoviSport(sportServiceInstance);

            testRimuoviAtleta(atletaServiceInstance);

            testTrovaAnomaliaDataFineMinDataInizio(sportServiceInstance);

            testSommaNumeroMedaglieSportFiniti(atletaServiceInstance, sportServiceInstance);


        } catch (Throwable e) {
            e.printStackTrace();
        } finally {
            // questa è necessaria per chiudere tutte le connessioni quindi rilasciare il
            // main
            EntityManagerUtil.shutdown();
        }

    }

    public static void testInserisciSport(SportService sportServiceInstance) throws Exception{
        System.out.println("..........testInserisciSport inizio..........");
        sportServiceInstance.insert(new Sport(TipoSport.BASKET, LocalDate.of(2025, 01, 01), LocalDate.of(2025, 10, 31)));
        sportServiceInstance.insert(new Sport(TipoSport.PALLAVOLO, LocalDate.of(2026, 02, 01), LocalDate.of(2027, 01, 01)));
        System.out.println("..........testInserisciSport fine..........\n");
    }

    public static void testInserisciAtleta(AtletaService atletaServiceInstance) throws Exception{
        System.out.println("..........testInserisceAtleta inizio..........");
        atletaServiceInstance.insert(new Atleta("Mario", "Rossi", LocalDate.of(1995, 03, 20), "AAAA", 0));
        atletaServiceInstance.insert(new Atleta("Luigi", "Verdi", LocalDate.of(1995, 03, 19), "BBBB",0));
        System.out.println("..........testInserisceAtleta fine.........\n");
    }

    public static void testAssegnaSportAdAtleta(AtletaService atletaServiceInstance, SportService sportServiceInstance) throws Exception{
        System.out.println("..........testAssegnaSportAdAtleta inizio..........");
        List<Atleta> listaAtleti = atletaServiceInstance.list();
        if(listaAtleti == null || listaAtleti.size() == 0){
            throw new Exception("TestAssegnaSportAdAtleta FAILED -> lista atleta vuota");
        }
        List<Sport> listaSport = sportServiceInstance.list();
        if(listaSport == null || listaSport.size() == 0){
            throw new Exception("TestAssegnaSportAdAtleta FAILED -> lista sport vuota");
        }

        Atleta atleta1 = listaAtleti.get(0);
        Atleta atleta2 = listaAtleti.get(1);

        Sport sport1 = listaSport.get(0);
        Sport sport2 = listaSport.get(1);

        sportServiceInstance.aggiungiSport(atleta1, sport1);
        sportServiceInstance.aggiungiSport(atleta2, sport1);

        System.out.println("..........testAssegnaSportAdAtleta fine PASSED..........\n");
    }

    public static void testScollegaAtletaDaSport(AtletaService atletaServiceInstance, SportService sportServiceInstance) throws Exception{
        System.out.println("..........testScollegaAtletaDaSport inizio..........");
        List<Atleta> listaAtleti = atletaServiceInstance.list();
        if(listaAtleti == null || listaAtleti.size() == 0){
            throw new Exception("testScollegaAtletaDaSport FAILED -> lista atleta vuota");
        }
        List<Sport> listaSport = sportServiceInstance.list();
        if(listaSport == null || listaSport.size() == 0){
            throw new Exception("testScollegaAtletaDaSport FAILED -> lista sport vuota");
        }
        Atleta atleta = listaAtleti.get(0);
        Sport sport = listaSport.get(0);

        atletaServiceInstance.scollegaAtletaDaSport(atleta, sport);

        System.out.println("..........testScollegaAtletaDaSport fine PASSED..........");
    }

    public static void testAggiornaSport(SportService sportServiceInstance) throws Exception{
        System.out.println("..........testAggiornaSport inizio..........");
        List<Sport> listaSport = sportServiceInstance.list();
        if(listaSport == null || listaSport.size() == 0){
            throw new Exception("testAggiornaSport FAILED -> lista sport vuota");
        }
        Sport sportDaAggiornare = listaSport.get(0);
        sportDaAggiornare.setDatafine(LocalDate.of(2028, 01 ,01));
        sportServiceInstance.update(sportDaAggiornare);
        System.out.println("..........testAggiornaSport fine PASSED..........");
    }

    public static void testAggiornaAtleta(AtletaService atletaService) throws Exception{
        System.out.println("..........testAggiornaAtleta inizio..........");
        List<Atleta> listaAtleti = atletaService.list();
        Atleta atletaDaAggiornare = listaAtleti.get(0);
        atletaDaAggiornare.setName("Marco");
        atletaService.update(atletaDaAggiornare);
        System.out.println("..........testAggiornaAtleta fine PASSED..........");
    }

    public static void testRimuoviSport(SportService sportService) throws Exception{
        System.out.println("..........testRimuoviSport inizio..........");
        Sport sportAggiunto = new Sport(TipoSport.PALLAVOLO, LocalDate.now(), LocalDate.of(2026, 03, 20));
        sportService.insert(sportAggiunto);
        List<Sport> listaSport = sportService.list();
        Sport sportDaRimuovere = listaSport.get(listaSport.size() - 1);
        sportService.delete(sportDaRimuovere);
        if(sportService.list().size() != listaSport.size() - 1){
            throw new Exception("testRimuoviSport FAILED");
        }
        System.out.println("..........testRimuoviSport fine PASSED..........");

    }

    public static void testRimuoviAtleta(AtletaService atletaService) throws Exception{
        System.out.println("..........testRimuoviAtleta inizio..........");
        List<Atleta> listaAtleti = atletaService.list();
        Atleta atletaDaRimuovere = listaAtleti.get(0);
        atletaService.delete(atletaDaRimuovere);
        listaAtleti = atletaService.list();
        if(listaAtleti.size() != 1){
            throw new Exception("testRimuoviAtleta FAILED");
        }
        System.out.println("..........testRimuoviAtleta fine PASSED..........");
    }

    public static void testTrovaAnomaliaDataFineMinDataInizio(SportService sportService) throws Exception{
        System.out.println("..........testTrovaAnomaliaDataFineMinDataInizio inizio..........");
        sportService.insert(new Sport(TipoSport.CALCIO, LocalDate.of(2026, 1, 1), LocalDate.of(2025, 12, 1)));
        sportService.insert(new Sport(TipoSport.BASKET, LocalDate.of(2024, 5, 3), LocalDate.of(1990, 6, 29)));

        List<Sport> listaAnomalie = sportService.trovaAnomaliaDataFineMinDataInizio();
        if(listaAnomalie.size() != 2){
            throw new Exception("testTrovaAnomaliaDataFineMinDataInizio FAILED");
        }

        System.out.println("..........testTrovaAnomaliaDataFineMinDataInizio fine PASSED..........");
    }


    public static void testSommaNumeroMedaglieSportFiniti(AtletaService atletaService, SportService sportService) throws Exception{
        System.out.println("..........testSommaNumeroMedaglieSportFiniti inizio..........");
        Sport sport1 = new Sport(TipoSport.EQUITAZIONE, LocalDate.of(2025, 01, 10), LocalDate.of(2025, 10, 15));
        sportService.insert(sport1);
        Atleta atleta1 = new Atleta("Giovanna", "D'Arco", LocalDate.of(1999, 5, 10), "HHHHH", 2);
        Atleta atleta2 = new Atleta("Salvatore", "Cavallo", LocalDate.of(1998, 4, 10), "KKKK", 5);
        atletaService.insert(atleta1);
        atletaService.insert(atleta2);
        sportService.aggiungiSport(atleta1, sport1);
        sportService.aggiungiSport(atleta2, sport1);
        List<Sport> listaSport = sportService.list();
        List<Atleta> listaAtleti = atletaService.list();
        if(listaSport.size() == 0 || listaSport == null || listaAtleti.size() == 0 || listaAtleti == null){
            throw new Exception("testSommaNumeroMedaglieSportFiniti FAILED -> non sono presenti sport o atleti");
        }
        int result = atletaService.sommaNumeroMedaglieSportFiniti();
        if(result == 0){
            throw new Exception("testSommaNumeroMedaglieSportFiniti FAILED -> nessuna medaglia trovata");
        }
        System.out.println("..........testSommaNumeroMedaglieSportFiniti fine PASSED..........");

    }
}
