package org.example.eccezioni;

public class BatteriaScaricaException extends RossiGoException{

    Integer batteria;

    public BatteriaScaricaException(String msg,String pack, Integer batteria) {
        super(msg, pack);
        this.batteria = batteria;
    }
}
