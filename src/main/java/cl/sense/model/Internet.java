package cl.sense.model;

public class Internet extends Service {

    private int speed;

    public Internet(String name, double monthlyCost, int speed) {
        super(name, monthlyCost);
        this.speed = speed;
    }

    @Override
    public double calculateMonthlyCost() {
        if( speed > 500 ) {
            return getMonthlyCost() + 10000;
        }
        return getMonthlyCost();
    }
}
