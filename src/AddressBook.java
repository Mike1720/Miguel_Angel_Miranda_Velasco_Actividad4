import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AddressBook {

    private HashMap<String, String> contacts;
    private String fileName = "contacts.txt";
    private Scanner scanner;

    public AddressBook() {
        contacts = new HashMap<>();
        scanner = new Scanner(System.in);
        load();
    }

    public static void main(String[] args) {
        AddressBook addressBook = new AddressBook();
        addressBook.menu();
    }

    public void load() {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 2) {
                    contacts.put(data[0], data[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("Archivo no encontrado, se creará uno nuevo.");
        }
    }

    public void save() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                writer.println(entry.getKey() + "," + entry.getValue());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar los contactos.");
        }
    }

    public void list() {
        System.out.println("\nContactos:");
        if (contacts.isEmpty()) {
            System.out.println("No hay contactos.");
        } else {
            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
    }

    public void create() {
        System.out.print("Ingrese número telefónico: ");
        String number = scanner.nextLine();

        if (contacts.containsKey(number)) {
            System.out.println("El contacto ya existe.");
            return;
        }

        System.out.print("Ingrese nombre: ");
        String name = scanner.nextLine();

        contacts.put(number, name);
        save();
        System.out.println("Contacto guardado.");
    }


    public void delete() {

        if (contacts.isEmpty()) {
            System.out.println("No hay contactos para eliminar.");
            return;
        }

        System.out.print("Ingrese número telefónico a eliminar: ");
        String number = scanner.nextLine();

        if (contacts.remove(number) != null) {
            save();
            System.out.println("Contacto eliminado.");
        } else {
            System.out.println("Contacto no encontrado.");
        }
    }

    public void menu() {
        int option;

        do {
            System.out.println("\n--- AGENDA TELEFÓNICA ---");
            System.out.println("1. Listar contactos");
            System.out.println("2. Crear contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case 1:
                    list();
                    break;
                case 2:
                    create();
                    break;
                case 3:
                    delete();
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (option != 4);
    }
}
