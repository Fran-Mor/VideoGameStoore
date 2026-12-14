package cl.duoc.videogamestoore.dao;

public class PersistenciaException extends Exception {

    public PersistenciaException(String mensage){
        super(mensage);
    }

    public PersistenciaException(String mensage, Throwable causa){
        super(mensage,causa);
    }
}
