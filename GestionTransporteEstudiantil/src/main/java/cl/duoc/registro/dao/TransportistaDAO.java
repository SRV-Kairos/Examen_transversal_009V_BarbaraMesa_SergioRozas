package cl.duoc.registro.dao;

import java.util.List;

import cl.duoc.registro.model.Apoderado;
import cl.duoc.registro.model.Transportista;
import cl.duoc.registro.model.Vehiculo;

public interface TransportistaDAO {

    List<Transportista> obtenerTodos() throws PersistenciaException;


    Transportista obtenerPorId(int id) throws PersistenciaException;


    void insertar (Transportista transportista) throws PersistenciaException;


    void actualizar (Transportista transportista) throws PersistenciaException;


    void eliminar (int id) throws PersistenciaException;
}
