import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import static java.lang.String.*;

public class AddressBook {
    private Map<String, String> contacts;

    public AddressBook() {
        contacts = new HashMap<>();
    }
    // Cargar los contactos desde el archivo csv
    public void load(String fileName) {
            try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length == 2) {
                        String number = parts[0].trim();
                        String name = parts[1].trim();
                        contacts.put(number, name);
                    }
                }
            } catch (IOException e) {
                System.out.println("No se puede cargar el archivo: " + e.getMessage());
            }
        }

        //Guardar los contactos en archivo CSV
        public void save(String filename) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
                for (Map.Entry<String, String> entr : contacts.entrySet()) {
                    bw.write(entr.getKey() + "," + entr.getValue());
                    bw.newLine();
                }
            } catch (IOException e) {
                System.out.println("No se pudo guardar el archivo: " + e.getMessage());
            }
        }

        //Enlistar los contactos
        public void list() {
            System.out.println("Contactos");
            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }

        //Crear los contactos
        public void create() {
            Scanner sc = new Scanner(System.in);
            System.out.println("Ingrese nombre: ");
            String name = sc.nextLine();
            System.out.println("Ingrese numero: ");
            String number = sc.nextLine();

            if (contacts.containsKey(number)) {
                System.out.println("El numero ya existe en la agenda.");
            } else {
                contacts.put(number, name);
                save("contacts.csv");
                System.out.println("Contacto agregado correctamente.");
            }
        }
        //Eliminar los contactos
        public void delete() {
            Scanner sc = new Scanner(System.in);
            System.out.println("Ingrese numero a eliminar: ");
            String number = sc.nextLine();

            if (contacts.containsKey(number)) {
                contacts.remove(number);
                save("contacts.csv");
                System.out.println("Contacto eliminado correctamente.");
            } else {
                System.out.println("Numero no encontrado.");
            }
        }
}

