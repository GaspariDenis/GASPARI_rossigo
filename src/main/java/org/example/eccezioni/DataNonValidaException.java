package org.example.eccezioni;

import java.time.LocalDateTime;
import java.util.Date;

public class DataNonValidaException extends RossiGoException{
    LocalDateTime inizio;
    LocalDateTime fine;

    public DataNonValidaException(String msg, String pack, LocalDateTime inizio, LocalDateTime fine) {
        super(msg, pack);
        this.inizio = inizio;
        this.fine = fine;
    }
}
