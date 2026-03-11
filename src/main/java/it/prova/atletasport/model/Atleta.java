package it.prova.atletasport.model;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "atleta")
public class Atleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nome")
    private String name;
    @Column(name = "cognome")
    private String cognome;
    @Column(name = "datadinascita")
    private LocalDate datadinascita;
    @Column(name = "codice")
    private String codice;
    @Column(name = "numeromedaglievinte")
    private int numeroMedaglieVinte;
    @ManyToMany
    @JoinTable(name = "atleta_sport",
    joinColumns = @JoinColumn(name = "atleta_id", referencedColumnName = "id"),
    inverseJoinColumns = @JoinColumn(name = "sport_id", referencedColumnName = "id"))
    private Set<Sport> sport =new HashSet<>(0);


    public Atleta() {
    }

    public Atleta(String name, String cognome, LocalDate datadinascita, String codice, int numeroMedagliVinte) {
        this.name = name;
        this.cognome = cognome;
        this.datadinascita = datadinascita;
        this.codice = codice;
        this.numeroMedaglieVinte = numeroMedagliVinte;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public LocalDate getDatadinascita() {
        return datadinascita;
    }

    public void setDatadinascita(LocalDate datadinascita) {
        this.datadinascita = datadinascita;
    }

    public String getCodice() {
        return codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }

    public int getNumeroMedaglieVinte() {
        return numeroMedaglieVinte;
    }

    public void setNumeroMedaglieVinte(int numeroMedagliVinte) {
        this.numeroMedaglieVinte = numeroMedagliVinte;
    }

    public Set<Sport> getSport() {
        return sport;
    }

    public void setSport(Set<Sport> sport) {
        this.sport = sport;
    }
}
