package org.example.eccezioni;

import org.example.modello.Stato;

public class VeicoloNonDisponibileException extends RossiGoException{
    Stato stato;

    public VeicoloNonDisponibileException(String msg,String pack, Stato stato) {
        super(msg, pack);
        this.stato = stato;
    }
}
