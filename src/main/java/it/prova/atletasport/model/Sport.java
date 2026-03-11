package it.prova.atletasport.model;


import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "sport")
public class Sport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Enumerated(EnumType.STRING)
    private TipoSport descrizione = TipoSport.NUOTO;
    @Column(name = "datainizio")
    private LocalDate datainizio;
    @Column(name = "datafine")
    private LocalDate datafine;

    public Sport() {
    }

    public Sport(TipoSport descrizione, LocalDate datainizio, LocalDate datafine) {
        this.descrizione = descrizione;
        this.datainizio = datainizio;
        this.datafine = datafine;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoSport getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(TipoSport descrizione) {
        this.descrizione = descrizione;
    }

    public LocalDate getDatainizio() {
        return datainizio;
    }

    public void setDatainizio(LocalDate datainizio) {
        this.datainizio = datainizio;
    }

    public LocalDate getDatafine() {
        return datafine;
    }

    public void setDatafine(LocalDate datafine) {
        this.datafine = datafine;
    }
}
