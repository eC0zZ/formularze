package com.example.formularze;

public class samochod {
    String model, marka, historia;
    int rocznik;
    boolean czyPierwszyWlasciciel;

    public samochod(String model, String marka, String historia, int rocznik, boolean czyPierwszyWlasciciel) {
        this.model = model;
        this.marka = marka;
        this.historia = historia;
        this.rocznik = rocznik;
        this.czyPierwszyWlasciciel = czyPierwszyWlasciciel;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public boolean isCzyPierwszyWlasciciel() {
        return czyPierwszyWlasciciel;
    }

    public void setCzyPierwszyWlasciciel(boolean czyPierwszyWlasciciel) {
        this.czyPierwszyWlasciciel = czyPierwszyWlasciciel;
    }

    public int getRocznik() {
        return rocznik;
    }

    public void setRocznik(int rocznik) {
        this.rocznik = rocznik;
    }

    public String getHistoria() {
        return historia;
    }

    public void setHistoria(String historia) {
        this.historia = historia;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }
}
