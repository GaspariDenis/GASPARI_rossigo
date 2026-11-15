package org.example.eccezioni;

public class EmailNonValidaException extends RossiGoException{
    String email;

    public EmailNonValidaException(String msg,String pack, String email) {
        super(msg, pack);
        this.email = email;
    }
}
