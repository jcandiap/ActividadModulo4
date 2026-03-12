package cl.sense;

import cl.sense.service.ApplicationService;
import cl.sense.service.Notificator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Notificator notificator = System.out::println;
        ApplicationService service = new ApplicationService(notificator);

        boolean running = true;
        while (running) {
            System.out.println("\n=== Menú de Gestión de Servicios ===");
            System.out.println("1. Registrar Cliente");
            System.out.println("2. Agregar Servicio de Internet a Cliente");
            System.out.println("3. Agregar Servicio de Telefonía a Cliente");
            System.out.println("4. Agregar Servicio de Televisión a Cliente");
            System.out.println("5. Calcular Total a Pagar por Cliente");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            int option = -1;
            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida. Por favor, ingrese un número.");
                continue;
            }

            try {
                switch (option) {
                    case 1:
                        System.out.print("Ingrese RUT del cliente: ");
                        String rutCliente = scanner.nextLine();
                        System.out.print("Ingrese Nombre del cliente: ");
                        String nombreCliente = scanner.nextLine();
                        service.registerClient(rutCliente, nombreCliente);
                        System.out.println("Cliente registrado exitosamente.");
                        break;
                    case 2:
                        System.out.print("Ingrese RUT del cliente: ");
                        String rutInt = scanner.nextLine();
                        System.out.print("Ingrese Nombre del servicio (ej. Plan Hogar): ");
                        String nombreInt = scanner.nextLine();
                        System.out.print("Ingrese Costo base: ");
                        double costoInt = Double.parseDouble(scanner.nextLine());
                        System.out.print("Ingrese Velocidad (Mbps): ");
                        int velocidadInt = Integer.parseInt(scanner.nextLine());
                        service.addInternetService(rutInt, nombreInt, costoInt, velocidadInt);
                        System.out.println("Servicio de Internet agregado.");
                        break;
                    case 3:
                        System.out.print("Ingrese RUT del cliente: ");
                        String rutTel = scanner.nextLine();
                        System.out.print("Ingrese Nombre del servicio (ej. Plan Móvil): ");
                        String nombreTel = scanner.nextLine();
                        System.out.print("Ingrese Costo base: ");
                        double costoTel = Double.parseDouble(scanner.nextLine());
                        System.out.print("Ingrese Minutos incluidos: ");
                        int minutosTel = Integer.parseInt(scanner.nextLine());
                        service.addTelephonyService(rutTel, nombreTel, costoTel, minutosTel);
                        System.out.println("Servicio de Telefonía agregado.");
                        break;
                    case 4:
                        System.out.print("Ingrese RUT del cliente: ");
                        String rutTv = scanner.nextLine();
                        System.out.print("Ingrese Nombre del servicio (ej. Plan Premium): ");
                        String nombreTv = scanner.nextLine();
                        System.out.print("Ingrese Costo base: ");
                        double costoTv = Double.parseDouble(scanner.nextLine());
                        System.out.print("¿Es HD? (true/false): ");
                        boolean isHdTv = Boolean.parseBoolean(scanner.nextLine());
                        service.addTelevisionService(rutTv, nombreTv, costoTv, isHdTv);
                        System.out.println("Servicio de Televisión agregado.");
                        break;
                    case 5:
                        System.out.print("Ingrese RUT del cliente a calcular: ");
                        String rutCalc = scanner.nextLine();
                        service.calculateTotalForClient(rutCalc);
                        break;
                    case 6:
                        System.out.println("Saliendo del sistema...");
                        running = false;
                        break;
                    default:
                        System.out.println("Opción no válida. Intente nuevamente.");
                }
            } catch (Exception e) {
                System.out.println("Error procesando la entrada: " + e.getMessage());
            }
        }
        scanner.close();
    }
}