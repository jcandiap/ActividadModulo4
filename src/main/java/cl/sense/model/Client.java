package cl.sense.model;

import java.util.HashSet;
import java.util.Set;

public class Client {

    private String documentId;
    private String name;
    private Set<Service> services;

    public Client() {
        this.services = new HashSet<>();
    }

    public Client(String documentId, String name) {
        this.documentId = documentId;
        this.name = name;
        this.services = new HashSet<>();
    }

    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Service> getServices() {
        return new HashSet<>(services);
    }

    public void addService(Service service) {
        if( service != null ){
            this.services.add(service);
        }
    }

    @Override
    public String toString() {
        return "Client{" +
                "documentId='" + documentId + '\'' +
                ", name='" + name + '\'' +
                ", services=" + services +
                '}';
    }
}
