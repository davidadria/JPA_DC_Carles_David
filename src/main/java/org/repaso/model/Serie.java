package org.repaso.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "serie")
public class Serie {
    @Id
    private int id;

    @Column(name = "titulo", length = 120, nullable = false)
    private String titulo;

    @Column(name = "anio_estreno", nullable = false)
    private int anio_estreno;

    @OneToMany(mappedBy = "serie")
    private List<Episodio> episodios = new ArrayList<>();

    public Serie(){

    }

    public Serie(int id, String titulo, int anio_estreno) {
        this.id = id;
        this.titulo = titulo;
        this.anio_estreno = anio_estreno;
    }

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

    public int getAnio_estreno() {
        return anio_estreno;
    }

    public void setAnio_estreno(int anio_estreno) {
        this.anio_estreno = anio_estreno;
    }

    public List<Episodio> getEpisodios() {
        return episodios;
    }

    public void setEpisodios(List<Episodio> episodios) {
        this.episodios = episodios;
    }
}
