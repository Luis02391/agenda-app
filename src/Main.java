import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Creamos la agenda
        final ListaEnlazadaAgenda agenda = new ListaEnlazadaAgenda();
        // Creamos el Scanner
        final Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("**** Agenda de Contactos ****");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Eliminar contacto por nombre");
            System.out.println("3. Mostrar contactos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    final String nombre = sc.nextLine();
                    System.out.print("Telefono: ");
                    final String telefono = sc.nextLine();
                    System.out.print("Correo: ");
                    final String correo = sc.nextLine();
                    agenda.agregarContacto(nombre, telefono, correo);
                    break;
                case 2:
                    System.out.print("Ingrese el nombre a eliminar: ");
                    final String nombreEliminar = sc.nextLine();
                    agenda.eliminarContacto(nombreEliminar);
                    break;
                case 3:
                    agenda.mostrarContactos();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }
}