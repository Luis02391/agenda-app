public class Nodo extends Contacto {

    // Atributos
    Nodo siguiente;

    // Constructor
    public Nodo(String nombre, String telefono, String correo) {
        super(nombre, telefono, correo);
        this.siguiente = null;
    }
}
