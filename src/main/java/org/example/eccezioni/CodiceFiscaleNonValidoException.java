package org.example.eccezioni;

public class CodiceFiscaleNonValidoException extends RossiGoException{
    String codiceFiscale;

    public CodiceFiscaleNonValidoException(String msg,String pack, String codiceFiscale) {
        super(msg, pack);
        this.codiceFiscale = codiceFiscale;
    }
}
