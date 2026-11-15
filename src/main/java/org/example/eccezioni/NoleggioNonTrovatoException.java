package org.example.eccezioni;

public class NoleggioNonTrovatoException extends RossiGoException {
    public NoleggioNonTrovatoException(String message,String pack)
    {
        super(message, pack);
    }
}
