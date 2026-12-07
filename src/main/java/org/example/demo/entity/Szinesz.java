package org.example.demo.entity;
import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
@Entity
@Table(name = "szinesz")
public class Szinesz {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nev", nullable = false, length = 100)
    private String nev;
    @Column(name = "szuletesinev", length = 100)
    private String szuletesinev;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Column(name = "valasztas", nullable = false)
    private LocalDate valasztas;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Column(name = "szuletett", nullable = false)
    private LocalDate szuletett;
    @Column(name = "szuletesihely", nullable = false, length = 100)
    private String szuletesihely;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Column(name = "elhunyt")
    private LocalDate elhunyt;
    @Column(name = "halalozasihely", length = 100)
    private String halalozasihely;

    public Szinesz() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNev() {
        return nev;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }

    public String getSzuletesinev() {
        return szuletesinev;
    }

    public void setSzuletesinev(String szuletesinev) {
        this.szuletesinev = szuletesinev;
    }

    public LocalDate getValasztas() {
        return valasztas;
    }

    public void setValasztas(LocalDate valasztas) {
        this.valasztas = valasztas;
    }

    public LocalDate getSzuletett() {
        return szuletett;
    }

    public void setSzuletett(LocalDate szuletett) {
        this.szuletett = szuletett;
    }

    public String getSzuletesihely() {
        return szuletesihely;
    }

    public void setSzuletesihely(String szuletesihely) {
        this.szuletesihely = szuletesihely;
    }

    public LocalDate getElhunyt() {
        return elhunyt;
    }

    public void setElhunyt(LocalDate elhunyt) {
        this.elhunyt = elhunyt;
    }

    public String getHalalozasihely() {
        return halalozasihely;
    }

    public void setHalalozasihely(String halalozasihely) {
        this.halalozasihely = halalozasihely;
    }
}
