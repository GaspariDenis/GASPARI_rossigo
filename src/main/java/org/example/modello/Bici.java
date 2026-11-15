package org.example.modello;

public class Bici  extends Veicolo{

    public Integer getMarce() {
        return marce;
    }

    Integer marce;

    public Bici(String codice, Integer livelloBatteria, Stato stato, Double consumo, Integer marce, Double tariffa) {
        super(codice, livelloBatteria, stato, consumo, 0.15);
        this.marce = marce;
    }

    @Override
    public double calcolaCosto(int minuti) {
        return tariffa * minuti;
    }

    @Override
    public double consumoBatteriaPerMinuto() {
        return consumo;
    }

    Integer getNumeroMarce() {
        return marce;
    }

    @Override
    public String toString() {
        return "[BICI] " + super.toString() + ", marce: " + marce;
    }
}
