package acapoo1.modelo;

/**
 * Representa un estudiante con datos académicos: asignatura y dos notas parciales.
 * Hereda de Persona (nombre). Calcula promedio e interpretación según criterio oficial.
 */
public class Estudiante extends Persona {

    private String asignatura;
    private double nota1;
    private double nota2;
    private final InterpretadorNotas interpretador;

    /**
     * Crea un estudiante con nombre, asignatura y dos notas.
     * Usa el interpretador por defecto (oficial) para la interpretación.
     *
     * @param nombre     nombre del estudiante
     * @param asignatura nombre de la materia
     * @param nota1      primera nota parcial
     * @param nota2      segunda nota parcial
     */
    public Estudiante(String nombre, String asignatura, double nota1, double nota2) {
        this(nombre, asignatura, nota1, nota2, new InterpretadorOficial());
    }

    /**
     * Crea un estudiante inyectando el interpretador de notas (polimorfismo).
     *
     * @param nombre        nombre del estudiante
     * @param asignatura    nombre de la materia
     * @param nota1         primera nota parcial
     * @param nota2         segunda nota parcial
     * @param interpretador implementación de InterpretadorNotas
     */
    public Estudiante(String nombre, String asignatura, double nota1, double nota2,
                       InterpretadorNotas interpretador) {
        super(nombre);
        this.asignatura = asignatura;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.interpretador = interpretador;
    }

    /**
     * Calcula el promedio según la fórmula: (nota1 + nota2) / 2.
     *
     * @return promedio de las dos notas
     */
    public double getPromedio() {
        return (nota1 + nota2) / 2.0;
    }

    /**
     * Obtiene la interpretación del promedio (Pierde, Habilita, Gana).
     *
     * @return interpretación según criterio oficial
     */
    public String getInterpretacion() {
        return interpretador.interpretar(getPromedio());
    }

    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }
}
