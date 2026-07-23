package rules;

import models.Car;

public class SpeedRule extends Rule {

    private Car.Type carType;
    private int maxSpeed;

    public SpeedRule(Car.Type carType, int maxSpeed, int fine) {
        super(carType + " Speed Rule", fine);
        this.carType = carType;
        this.maxSpeed = maxSpeed;
    }

    @Override
    public boolean isViolated(Car car) {
        return car.getType() == carType && car.getSpeed() > maxSpeed;
    }

    @Override
    public String getDescription(Car car) {
        return "speed of " + car.getSpeed()
                + " exceeded max allowed "
                + maxSpeed;
    }
}