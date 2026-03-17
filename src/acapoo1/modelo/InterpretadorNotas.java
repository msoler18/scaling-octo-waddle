package acapoo1.modelo;

/**
 * Contrato para interpretar un promedio de notas según criterios definidos.
 * Demuestra abstracción mediante una interfaz.
 */
public interface InterpretadorNotas {

    /**
     * Devuelve la interpretación del promedio (ej. "Pierde", "Habilita", "Gana").
     *
     * @param promedio valor del promedio a interpretar
     * @return texto que describe el resultado según el criterio oficial
     */
    String interpretar(double promedio);
}
