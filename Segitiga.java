package com.mycompany.tugas5pbo;

public class Segitiga {
    double alas;
    double tinggi;
    double sisi;

    public Segitiga(double alas, double tinggi, double sisi) {
        this.alas = alas;
        this.tinggi = tinggi;
        this.sisi = sisi;
    }
    public double getLuas() {
        return (alas * tinggi) / 2;
    }
    public double getKeliling() {
        return sisi * 3;
    }
    public void setAlas(double alas) {
        this.alas = alas;
    }
    public void setTinggi(double tinggi) {
        this.tinggi = tinggi;
    }
    public void setSisi(double sisi) {
        this.sisi = sisi;
    }
}