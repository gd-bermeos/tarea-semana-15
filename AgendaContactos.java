package tareas15;

import java.util.HashMap;
import java.util.Scanner;

public class AgendaContactos {

    public static void main(String[] args) {

        HashMap<String, String> contactos = new HashMap<>();
        Scanner entrada = new Scanner(System.in);

        // Agregar contactos
        System.out.println("=== REGISTRO DE CONTACTOS ===");
        for (int i = 0; i < 3; i++) {
            System.out.print("Ingrese nombre: ");
            String nombre = entrada.nextLine();

            System.out.print("Ingrese telefono: ");
            String telefono = entrada.nextLine();

            contactos.put(nombre, telefono);
        }

        // Mostrar contactos
        System.out.println("\n=== LISTA DE CONTACTOS ===");
        contactos.keySet().forEach(nombre -> {
            System.out.println(nombre + ": " + contactos.get(nombre));
        });

        // Buscar contacto
        System.out.print("\nIngrese nombre a buscar: ");
        String buscar = entrada.nextLine();

        if (contactos.containsKey(buscar)) {
            System.out.println("Telefono: " + contactos.get(buscar));
        } else {
            System.out.println("Contacto no encontrado");
        }

        // Eliminar contacto
        System.out.print("\nIngrese nombre a eliminar: ");
        String eliminar = entrada.nextLine();

        if (contactos.containsKey(eliminar)) {
            contactos.remove(eliminar);
            System.out.println("Contacto eliminado");
        } else {
            System.out.println("Contacto no existe");
        }

        // Mostrar lista actualizada
        System.out.println("\n=== CONTACTOS ACTUALIZADOS ===");
        contactos.keySet().forEach(nombre -> {
            System.out.println(nombre + ": " + contactos.get(nombre));
        });
    }
}