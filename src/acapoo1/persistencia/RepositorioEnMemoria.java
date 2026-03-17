package acapoo1.persistencia;

import acapoo1.modelo.Estudiante;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del repositorio que almacena registros en memoria (ArrayList).
 * Los datos se pierden al cerrar la aplicación.
 */
public class RepositorioEnMemoria implements RepositorioRegistros {

    private final List<Estudiante> registros = new ArrayList<>();

    @Override
    public void guardar(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser null");
        }
        registros.add(estudiante);
    }

    @Override
    public void actualizar(int index, Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser null");
        }
        if (index < 0 || index >= registros.size()) {
            throw new IndexOutOfBoundsException("Índice inválido: " + index);
        }
        registros.set(index, estudiante);
    }

    @Override
    public void eliminar(int index) {
        if (index < 0 || index >= registros.size()) {
            throw new IndexOutOfBoundsException("Índice inválido: " + index);
        }
        registros.remove(index);
    }

    @Override
    public List<Estudiante> listar() {
        return new ArrayList<>(registros);
    }
}
