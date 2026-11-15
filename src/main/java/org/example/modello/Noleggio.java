package org.example.modello;

import org.example.eccezioni.DataNonValidaException;

import java.time.LocalDateTime;
import java.util.Date;

//Noleggio (utente, veicolo, orario di inizio, orario di fine)
public class Noleggio {
    public String getUtente() {
        return utente;
    }

    public void setUtente(String utente) {
        this.utente = utente;
    }

    public String getVeicolo() {
        return veicolo;
    }

    public void setVeicolo(String veicolo) {
        this.veicolo = veicolo;
    }

    public LocalDateTime getInizio() {
        return inizio;
    }

    public void setInizio(LocalDateTime inizio) {
        this.inizio = inizio;
    }

    public LocalDateTime getFine() {
        return fine;
    }

    public void setFine(LocalDateTime fine) {
        this.fine = fine;
    }

    public String utente;
    public String veicolo;
    public LocalDateTime inizio;
    public LocalDateTime fine;

    public Noleggio(String utente, String veicolo, LocalDateTime inizio) {
        this.utente = utente;
        this.veicolo = veicolo;
        this.inizio = inizio;
        this.fine = null;
    }

    public void inserisciDataFine(LocalDateTime fine) throws DataNonValidaException {
        if(inizio.isAfter(fine)){
            throw new DataNonValidaException("La data d'inizio è dopo quella di fine.","noleggio", inizio, fine);
        }
        this.fine = fine;
    }

    @Override
    public String toString(){
        return "------------------------------------------------------" +
                "\nutente: " + utente +
                "\nveicolo: " + veicolo +
                "\ndata inizio: " +  inizio.toString() +
                "\ndata fine: " + fine.toString() + "\n";
    }
}
