package org.example.servizio;

import org.example.eccezioni.*;
import org.example.modello.Noleggio;
import org.example.modello.Stato;
import org.example.modello.Utente;
import org.example.modello.Veicolo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;

public class FlottaService {
    ArrayList<Veicolo> listaVeicoli;
    ArrayList<Utente> listaUtenti;
    ArrayList<Noleggio> listaNoleggi;
    private Database db;

    private static FlottaService instance;

    private FlottaService() {

        try{
            db = Database.getInstance();
            listaVeicoli = db.getAllVeicoli();
            listaUtenti = db.getAllUtenti();
            listaNoleggi = db.getAllNoleggi();
        }catch (Exception e){
            listaVeicoli = new ArrayList<>();
            listaUtenti = new ArrayList<>();
            listaNoleggi = new ArrayList<>();
        }
    }

    public static FlottaService getInstance(){
        if(instance == null)
            instance = new FlottaService();
        return instance;
    }

    public void registraVeicolo(Veicolo veicolo) {
        try {
            db.addVeicolo(veicolo);
        }catch (Exception _){

        }
        listaVeicoli.add(veicolo);
    }

    public void registraUtente(Utente u){
        try {
            db.addUtente(u);
        }catch (Exception _){}
        listaUtenti.add(u);
    }

    public void sbloccaVeicolo(String codice, String idUtente) throws RossiGoException {
        Veicolo v = veicoloExist(codice);
        if(v == null){
            throw new VeicoloNonTrovatoException("Veicolo: " + codice +" non trovato.","flottaService" , codice);
        }
        Stato s = v.getStato();

        if(v.getLivelloBatteria() <= 15){
            mettiInRicarica(codice);
        }

        if(s == Stato.IN_CARICA){
            throw new BatteriaScaricaException("Batteria in ricarica","flottaService", v.getLivelloBatteria());
        }

        if(s == Stato.IN_USO) {
            throw new VeicoloNonDisponibileException("Veicolo già utilizzato da un utente.",
                    "flottaService",
                    Stato.IN_USO);
        }


        Utente u = userExist(idUtente);
        if(u == null){
            throw new UtenteNonTrovatoException("Utente: " + idUtente + " non esiste.","flottaService", idUtente);
        }

        if(u.getCredito() < 1) {
            throw new CreditoInsufficienteException("Il credito dell'utente :" + idUtente + " è insufficente.",
                    "flottaService",
                    u.getCredito());
        }

        Noleggio n = new Noleggio(
                u.getId(),
                v.getCodice(),
                LocalDateTime.now()
        );
        db.addNoleggio(n);
        listaNoleggi.add(n);

        v.setStato(Stato.IN_USO);

        updateVeicolo(v);
    }

    public void terminaNoleggio(String codice, String idUtente, int minutiUsati) throws RossiGoException {
        Veicolo v = veicoloExist(codice);
        if(v == null){
            throw new VeicoloNonTrovatoException("Veicolo: " + codice +" non trovato.",
                    "flottaService",
                    codice);
        }

        Utente u = userExist(idUtente);
        if(u == null){
            throw new UtenteNonTrovatoException("Utente: " + idUtente + " non esiste.",
                    "flottaService",
                    idUtente);
        }

        double costo = v.calcolaCosto(minutiUsati) + 1;
        if(costo > u.getCredito()){
            throw new CreditoInsufficienteException("Il credito dell utente: "+ idUtente +" è troppo basso",
                    "flottaService",
                    u.getCredito());
        }
        u.setCredito(u.getCredito() - costo);

        double consumo = v.consumoBatteriaPerMinuto() * minutiUsati;

        v.setLivelloBatteria((v.getLivelloBatteria() - consumo < 0)? 0: (int) (v.getLivelloBatteria() - consumo));

        if(v.getLivelloBatteria() <= 15){
            mettiInRicarica(codice);
        }else{
            v.setStato(Stato.LIBERO);
        }

        Noleggio noleggio = noleggioExist(codice, idUtente);
        if(noleggio == null){
            throw new NoleggioNonTrovatoException(
                    "Noleggio valido con veicolo: " + codice + " e utente: " + idUtente + " non trovato",
                    "flottaService");
        }
        noleggio.inserisciDataFine(LocalDateTime.now());

        updateUtente(u);
        updateVeicolo(v);
        updateNoleggi(noleggio);
    }

    public void mettiInRicarica(String codice) throws VeicoloNonTrovatoException {
        Veicolo v = veicoloExist(codice);
        if(v == null){
            throw new VeicoloNonTrovatoException("Veicolo: " + codice +" non trovato.",
                    "flottaService",
                    codice);
        }

        v.setStato(Stato.IN_CARICA);
        Thread.startVirtualThread(()-> {
            try{
                Thread.sleep(10000);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }

            v.setLivelloBatteria(100);
            v.setStato(Stato.LIBERO);
        });
        updateVeicolo(v);
    }

    private Utente userExist(String id) {
        for(Utente u : listaUtenti){
            if(id.equals(u.getId())){
                return u;
            }
        }
        return null;
    }

    private Veicolo veicoloExist(String id) {
        for(Veicolo u : listaVeicoli){
            if(id.equals(u.getCodice())){
                return u;
            }
        }
        return null;
    }

    private Noleggio noleggioExist(String codice, String idUtente) {
        for(Noleggio n : listaNoleggi){
            if(n.utente.equals(idUtente) && n.veicolo.equals(codice) && n.fine == null){
                return n;
            }
        }
        return null;
    }

    private void updateVeicolo(Veicolo v) {
        try{
            db.updateVeicolo(v);
        }catch (Exception _){
        }
    }
    private void updateUtente(Utente u) {
        try {
            db.updateUtente(u);
        }catch (Exception _){
        }
    }

    private void updateNoleggi(Noleggio n) {
        try {
            db.updateNoleggio(n);
        }catch (Exception _) {}
    }

    public String allDetails() {
        String out = "Utenti:\n";
        for(Utente u : listaUtenti){
            out += u.toString() + ",\n";
        }
        out += "\nVeicolo:\n";
        for(Veicolo v : listaVeicoli){
            out += v.toString() + ",\n";
        }
        out += "\nStorico Noleggi:\n";
        for(Noleggio n : listaNoleggi){
            out += n.toString() + ",\n";
        }
        return out;
    }
}
