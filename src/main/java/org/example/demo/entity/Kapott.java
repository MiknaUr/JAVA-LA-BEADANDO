package org.example.demo.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "kapott")
public class Kapott {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "ev", nullable = false)
    private Integer ev;
    @ManyToOne
    @JoinColumn(name = "szineszid", nullable = false)
    private Szinesz szinesz;
    @ManyToOne
    @JoinColumn(name = "elismeresid", nullable = false)
    private Elismeres elismeres;

    public Kapott() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getEv() {
        return ev;
    }

    public void setEv(Integer ev) {
        this.ev = ev;
    }

    public Szinesz getSzinesz() {
        return szinesz;
    }

    public void setSzinesz(Szinesz szinesz) {
        this.szinesz = szinesz;
    }

    public Elismeres getElismeres() {
        return elismeres;
    }

    public void setElismeres(Elismeres elismeres) {
        this.elismeres = elismeres;
    }
}
