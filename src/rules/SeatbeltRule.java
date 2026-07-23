package rules;

import models.Car;

public class SeatbeltRule extends Rule {

    public SeatbeltRule(int fine) {
        super("Seatbelt Rule", fine);
    }

    @Override
    public boolean isViolated(Car car) {
        return !car.isSeatbeltFastened();
    }

    @Override
    public String getDescription(Car car) {
        return "Seatbelt not fastened";
    }
}