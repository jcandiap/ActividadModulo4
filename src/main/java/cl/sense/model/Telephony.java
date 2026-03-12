package cl.sense.model;

public class Telephony extends Service {

    private int minutes;

    public Telephony(String name, double monthlyCost, int minutes) {
        super(name, monthlyCost);
        this.minutes = minutes;
    }

    @Override
    public double calculateMonthlyCost() {
        if( minutes > 300 ) {
            return getMonthlyCost() + 5000;
        }
        return getMonthlyCost();
    }
}
