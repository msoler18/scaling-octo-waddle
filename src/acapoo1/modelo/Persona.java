package acapoo1.modelo;

/**
 * Clase base que representa una persona con nombre.
 * Demuestra encapsulamiento mediante atributos privados y acceso por getters/setters.
 */
public class Persona {

    private String nombre;

    /**
     * Crea una persona con el nombre indicado.
     *
     * @param nombre nombre de la persona
     */
    public Persona(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el nombre de la persona.
     *
     * @return el nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la persona.
     *
     * @param nombre el nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
