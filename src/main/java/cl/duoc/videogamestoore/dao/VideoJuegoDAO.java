package cl.duoc.videogamestoore.dao;

import cl.duoc.videogamestoore.model.Cliente;
import cl.duoc.videogamestoore.model.Plataforma;
import cl.duoc.videogamestoore.model.VideoJuego;

import java.util.List;

public interface VideoJuegoDAO {

    List<VideoJuego> obtenerTodos()
            throws PersistenciaException;

    List<Plataforma> obtenerPlataformas()
            throws PersistenciaException;

    List<Cliente> obtenerClientes()
            throws PersistenciaException;

    void insertar(VideoJuego videoJuego)
            throws PersistenciaException;

    void actualizar(VideoJuego videoJuego)
            throws PersistenciaException;

    void eliminar (int id)
            throws PersistenciaException;

    void insertarCliente(Cliente cliente)
            throws PersistenciaException;
}
