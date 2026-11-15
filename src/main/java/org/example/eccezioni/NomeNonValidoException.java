package org.example.eccezioni;

public class NomeNonValidoException extends RossiGoException{
    String nome;

    public NomeNonValidoException(String msg,String pack, String nome) {
        super(msg, pack);
        this.nome = nome;
    }
}
