package org.example.eccezioni;

public class ErroreDatabaseException extends RossiGoException {
    public ErroreDatabaseException(String message, String pack)
    {
        super(message, pack);
    }
}
