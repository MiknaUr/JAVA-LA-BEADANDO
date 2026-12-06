package org.example.demo.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "elismeres")
public class Elismeres {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "megnevezes", nullable = false, length = 150)
    private String megnevezes;

    public Elismeres() {
    }

    public Elismeres(String megnevezes) {
        this.megnevezes = megnevezes;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMegnevezes() {
        return megnevezes;
    }

    public void setMegnevezes(String megnevezes) {
        this.megnevezes = megnevezes;
    }
}
