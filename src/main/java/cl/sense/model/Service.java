package cl.sense.model;

import java.util.Objects;

public abstract class Service {

    private String name;
    private double monthlyCost;

    public Service(String name, double monthlyCost) {
        this.name = name;
        this.monthlyCost = monthlyCost;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMonthlyCost() {
        return monthlyCost;
    }

    public void setMonthlyCost(double monthlyCost) {
        this.monthlyCost = monthlyCost;
    }

    public abstract double calculateMonthlyCost();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Service service = (Service) o;
        return Double.compare(service.monthlyCost, monthlyCost) == 0 &&
                Objects.equals(name, service.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, monthlyCost);
    }

    @Override
    public String toString() {
        return "Service{" +
                "name='" + name + '\'' +
                ", monthlyCost=" + monthlyCost +
                '}';
    }
}
