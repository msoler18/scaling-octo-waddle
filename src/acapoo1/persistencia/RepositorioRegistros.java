package acapoo1.persistencia;

import acapoo1.modelo.Estudiante;

import java.util.List;

/**
 * Contrato para almacenar y gestionar registros de estudiantes (CRUD).
 * Demuestra abstracción; las implementaciones pueden ser en memoria, archivo, etc.
 */
public interface RepositorioRegistros {

    /**
     * Guarda un nuevo registro de estudiante.
     *
     * @param estudiante estudiante a guardar
     */
    void guardar(Estudiante estudiante);

    /**
     * Actualiza el registro en la posición indicada.
     *
     * @param index      índice del registro (0-based)
     * @param estudiante datos actualizados
     */
    void actualizar(int index, Estudiante estudiante);

    /**
     * Elimina el registro en la posición indicada.
     *
     * @param index índice del registro (0-based)
     */
    void eliminar(int index);

    /**
     * Devuelve la lista de todos los registros.
     *
     * @return lista de estudiantes (no null)
     */
    List<Estudiante> listar();
}
