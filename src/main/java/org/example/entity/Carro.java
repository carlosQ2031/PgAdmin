package org.example.entity;

import java.math.BigDecimal;

public class Carro {

    //Atributos
    private Integer id;
    private String marca;
    private String modelo;
    private int anio;
    private BigDecimal precio;

    //Constructor
    public Carro() {
    }

    public Carro(Integer id, String marca, String modelo, int anio, BigDecimal precio) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
    }

    //Getters y Setters

    public Integer getId() {return id; }
    public void setId(Integer id) {this.id = id;}

    public String getMarca() {return marca;}
    public void setMarca(String marca) {this.marca = marca;}

    public String getModelo() {return modelo;}
    public void setModelo(String modelo) {this.modelo = modelo;}

    public int getAnio() {return anio;}
    public void setAnio(int anio) {this.anio = anio;}

    public BigDecimal getPrecio() {return precio;}
    public void setPrecio(BigDecimal precio) {this.precio = precio;}

    @Override
    public String toString() {
        return "Carro{" +
                "id=" + id +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", año=" + anio +
                ", precio=" + precio +
                '}';
    }
}