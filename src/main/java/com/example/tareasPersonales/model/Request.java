package com.example.tareasPersonales.model;

import java.time.LocalDate;

public class Request {
    private String titulo;
    private String contenido;


    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}

