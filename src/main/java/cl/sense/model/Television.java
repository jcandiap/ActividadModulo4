package cl.sense.model;

public class Television extends Service {

    private boolean isHd;

    public Television(String name, double monthlyCost, boolean isHd) {
        super(name, monthlyCost);
        this.isHd = isHd;
    }

    @Override
    public double calculateMonthlyCost() {
        if( isHd ) {
            return getMonthlyCost() + 7000;
        }
        return getMonthlyCost();
    }
}
