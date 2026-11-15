package org.example.eccezioni;

public class UtenteNonTrovatoException extends RossiGoException{
    String id;

    public UtenteNonTrovatoException(String msg,String pack, String id) {
        super(msg,pack);
        this.id = id;
    }
}
