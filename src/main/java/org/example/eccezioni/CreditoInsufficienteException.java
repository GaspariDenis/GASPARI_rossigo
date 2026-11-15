package org.example.eccezioni;

public class CreditoInsufficienteException extends RossiGoException{
    Double credito;

    public CreditoInsufficienteException(String msg,String pack, Double credito) {
        super(msg, pack);
        this.credito = credito;
    }
}
