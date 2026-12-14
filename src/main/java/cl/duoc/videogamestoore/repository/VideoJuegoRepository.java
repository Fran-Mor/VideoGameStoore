package cl.duoc.videogamestoore.repository;

import cl.duoc.videogamestoore.dao.PersistenciaException;
import cl.duoc.videogamestoore.dao.VideoJuegoDAO;
import cl.duoc.videogamestoore.model.Cliente;
import cl.duoc.videogamestoore.model.Plataforma;
import cl.duoc.videogamestoore.model.VideoJuego;

import java.util.ArrayList;
import java.util.List;

public class VideoJuegoRepository {

    private final VideoJuegoDAO dao;
    private final List<VideoJuego> videoJuegos;

    public VideoJuegoRepository(VideoJuegoDAO dao) {
        this.dao = dao;
        this.videoJuegos = new ArrayList<>();
    }

    public void cargar() throws PersistenciaException {
        videoJuegos.clear();
        videoJuegos.addAll(dao.obtenerTodos());
    }

    public List<Plataforma> obtenerPlataformas() throws PersistenciaException {
        return dao.obtenerPlataformas();
    }

    public List<Cliente> obtenerClientes() throws PersistenciaException {
        return dao.obtenerClientes();
    }

    public List<VideoJuego> obtenerTodos() {
        return new ArrayList<>(videoJuegos);
    }

    public void agregar(VideoJuego juego) throws PersistenciaException {
        for (VideoJuego existente : videoJuegos) {
            if (existente.getCodigo().equals(juego.getCodigo())) {
                throw new IllegalArgumentException(
                        "Ya existe un videojuego con el código " + juego.getCodigo()
                                + ". Usa otro código.");
            }
        }
        dao.insertar(juego);
        cargar();
    }

    public void actualizar(VideoJuego juego) throws PersistenciaException {
        dao.actualizar(juego);
        cargar();
    }

    public void eliminar(int id) throws PersistenciaException {
        dao.eliminar(id);
        cargar();
    }


    public void agregarCliente(Cliente cliente) throws PersistenciaException {
        for (Cliente existente : dao.obtenerClientes()) {
            if (existente.getRut().equals(cliente.getRut())) {
                throw new IllegalArgumentException("Ya existe un cliente con ese RUT");
            }
        }
        dao.insertarCliente(cliente);
    }

    public List<VideoJuego> buscarPorNombre(String texto) {
        List<VideoJuego> encontrados = new ArrayList<>();
        for (VideoJuego juego : videoJuegos) {
            if (juego.getNombre().toLowerCase().contains(texto.toLowerCase())) {
                encontrados.add(juego);
            }
        }
        return encontrados;
    }

    private static final String[] orden_estados = {"Ingresado", "Disponible", "Vendido"};

    private String siguienteEstado(String actual) {
        switch (actual) {
            case "Ingresado": return "Disponible";
            case "Disponible": return "Vendido";
            default: return null;
        }
    }

    public int calcularValorFinal(VideoJuego juego) {
        int base = juego.calcularPrecioFinal();

        int delCliente = 0;
        for (VideoJuego j : videoJuegos) {
            if (j.getCliente().getId() == juego.getCliente().getId()) {
                delCliente++;
            }
        }

        return delCliente >= 3 ? base * 90 / 100 : base;
    }




}
