package models;

import rules.Rule;
import java.util.List;

public class Fine {

    private Car car;
    private List<Rule> violatedRules;

    public Fine(Car car, List<Rule> violatedRules) {
        this.car = car;
        this.violatedRules = violatedRules;
    }

    public int getTotalAmount() {
        int total = 0;

        for (Rule rule : violatedRules) {
            total += rule.getFine();
        }

        return total;
    }

    public Car getCar() {
        return car;
    }

    public void print() {

        System.out.println("Traffic for car " + car.getPlateNumber());
        System.out.println("Total amount: " + getTotalAmount() + " EGP");
        System.out.println("Violations:");

        for (Rule rule : violatedRules) {
            System.out.println("- "
                    + rule.getDescription(car)
                    + " : "
                    + rule.getFine()
                    + " EGP");
        }
    }
}