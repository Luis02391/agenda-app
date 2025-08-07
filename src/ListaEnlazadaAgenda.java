public class ListaEnlazadaAgenda {

    private Nodo cabeza;

    // Constructor
    public ListaEnlazadaAgenda() {
        this.cabeza = null;
    }

    // Agrega un contacto
    public void agregarContacto(String nombre, String telefono, String correo) {
        // Agregar al inicio
        final Nodo nuevo = new Nodo(nombre, telefono, correo);
        if (cabeza == null) {
            // Agregar al inicio
            cabeza = nuevo;
        } else {
            // Mover al final
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                // Mover al siguiente
                actual = actual.siguiente;
            }
            // Agregar al final
            actual.siguiente = nuevo;
        }
        System.out.println("Contacto agregado correctamente.\n");
    }

    // Elimina un contacto
    public void eliminarContacto(String nombre) {
        if (cabeza == null) return;
        // Eliminar al inicio
        if (cabeza.getNombre().equalsIgnoreCase(nombre)) {
            cabeza = cabeza.siguiente;
            System.out.println("Contacto eliminado.\n");
            return;
        }
        Nodo actual = cabeza;
        while (actual.siguiente != null) {
            // Mover al siguiente
            if (actual.siguiente.getNombre().equalsIgnoreCase(nombre)) {
                actual.siguiente = actual.siguiente.siguiente;
                System.out.println("Contacto eliminado.\n");
                return;
            }
            actual = actual.siguiente;
        }
        System.out.println("No se encontró el contacto.\n");
    }

    // Muestra todos los contactos
    public void mostrarContactos() {
        if (cabeza == null) {
            System.out.println("La agenda está vacía.\n");
            return;
        }
        Nodo actual = cabeza;
        int i = 1;
        while (actual != null) {
            System.out.println("Contacto #" + i);
            actual.mostrar();
            System.out.println("++++++++++++++++++");
            actual = actual.siguiente;
            i++;
        }
    }
}
