package cl.duoc.registro.dao;

import java.util.List;

import cl.duoc.registro.model.Apoderado;
import cl.duoc.registro.model.Estudiante;

public interface EstudianteDAO {

    List<Estudiante> obtenerTodos() throws PersistenciaException;


    Estudiante obtenerPorId(int id) throws PersistenciaException;


    void insertar (Estudiante estudiante) throws PersistenciaException;


    void actualizar (Estudiante estudiante) throws PersistenciaException;


    void eliminar (int id) throws PersistenciaException;
}
