package org.example.eccezioni;

public class VeicoloNonTrovatoException extends RossiGoException {
    public String codice;

    public VeicoloNonTrovatoException(String message, String pack, String codice) {
        super(message, pack);
        this.codice = codice;
    }
}
