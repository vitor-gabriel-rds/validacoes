package com.sgc.modelos;

public class Celular {
    private String marca;
    private String modelo;
    private int bateria;

    public Celular() {
    }

    public Celular(String marca, String modelo, int bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getBateria() { return bateria; }
    public void setBateria(int bateria) { this.bateria = bateria; }

    public void carregar() {
        this.bateria = 100;
        System.out.println("O celular " + modelo + " está 100%");
    }

    @Override
    public String toString() {
        return "Celular [Marca: " + marca + ", Modelo: " + modelo + ", Bateria: " + bateria + "%]";
    }
}