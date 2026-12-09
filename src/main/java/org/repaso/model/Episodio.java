package org.repaso.model;

import jakarta.persistence.*;

@Entity
@Table(name = "episodio")
public class Episodio {
    @Id
    private int id;

    @Column(name = "titulo",nullable = false,length = 120)
    private String titulo;
    @Column(name = "numero",nullable = false)
    private int numero;
    @Column(name = "duracion_minutos",nullable = false)
    private int duracionMinutos;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "serie_id",nullable = false)
    private int series_id;

    protected Episodio() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public int getSeries_id() {
        return series_id;
    }

    public void setSeries_id(int series_id) {
        this.series_id = series_id;
    }
}
