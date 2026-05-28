package com.example.collection.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "opiniones")
public class Opinion {

    @Id
    @Field(targetType = FieldType.OBJECT_ID)
    private String id;
    
    private String marca;
    private String modelo;
    private String fuente;
    private String comentario;
    private String polaridad;


    public Opinion() {
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getFuente() {
        return fuente;
    }

    public void setFuente(String fuente) {
        this.fuente = fuente;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public String getPolaridad() {
        return polaridad;
    }

    public void setPolaridad(String polaridad) {
        this.polaridad = polaridad;
    }

    @Override
    public String toString() {
        return "Opinion [id=" + id + ", marca=" + marca + ", modelo=" + modelo + 
               ", fuente=" + fuente + ", polaridad=" + polaridad + "]";
    }
}