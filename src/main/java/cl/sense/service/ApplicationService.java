package cl.sense.service;

import cl.sense.model.*;

import java.util.HashMap;
import java.util.Map;

public class ApplicationService {

    private Map<String, Client> clients = new HashMap<>();
    private Notificator notificador;

    public ApplicationService(Notificator notificador) {
        this.notificador = notificador;
    }

    public void registerClient(String documentId, String name) {
        clients.put(documentId, new Client(documentId, name));
    }

    public void addInternetService(String rut, String name, double cost, int speed) {
        Client client = clients.get(rut);
        if (client != null) {
            client.addService(new Internet(name, cost, speed));
        }
    }

    public void addTelephonyService(String rut, String name, double cost, int minutes) {
        Client client = clients.get(rut);
        if (client != null) {
            client.addService(new Telephony(name, cost, minutes));
        }
    }

    public void addTelevisionService(String rut, String name, double cost, boolean isHd) {
        Client client = clients.get(rut);
        if (client != null) {
            client.addService(new Television(name, cost, isHd));
        }
    }

    public double calculateTotalForClient(String rut) {
        Client client = clients.get(rut);
        if (client == null) return 0;

        double total = client.getServices().stream()
                .mapToDouble(Service::calculateMonthlyCost)
                .sum();

        notificador.sendNotification("Total a pagar por " + client.getName() + ": $" + total);

        return total;
    }

}
