package rules;

import models.Car;

public abstract class Rule {

    private String name;
    private int fine;

    public Rule(String name, int fine) {
        this.name = name;
        this.fine = fine;
    }

    public String getName() {
        return name;
    }

    public int getFine() {
        return fine;
    }

    public abstract boolean isViolated(Car car);

    public abstract String getDescription(Car car);
}