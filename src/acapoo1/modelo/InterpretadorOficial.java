package acapoo1.modelo;

/**
 * Implementación oficial de interpretación de notas según rangos de la institución.
 * Nota menor a 2: Pierde; 2.1 a 2.9: Habilita; 3 o más: Gana.
 */
public class InterpretadorOficial implements InterpretadorNotas {

    private static final double UMBRAL_PIERDE = 2.0;
    private static final double UMBRAL_HABILITA_MAX = 2.9;
    private static final double UMBRAL_GANA = 3.0;

    @Override
    public String interpretar(double promedio) {
        if (promedio < UMBRAL_PIERDE) {
            return "Pierde";
        }
        if (promedio >= UMBRAL_GANA) {
            return "Gana";
        }
        if (promedio >= 2.1 && promedio <= UMBRAL_HABILITA_MAX) {
            return "Habilita";
        }
        return "Pierde";
    }
}
