package models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import rules.Rule;

public class QuRadar {

    private List<Rule> rules;
    private List<Fine> history;
    private Map<String, Integer> violatedRulesCount;

    public QuRadar() {
        rules = new ArrayList<>();
        history = new ArrayList<>();
        violatedRulesCount = new HashMap<>();
    }

    public void addRule(Rule rule) {
        rules.add(rule);
    }

    public Fine observe(Car car) {

        List<Rule> violatedRules = new ArrayList<>();

        for (Rule rule : rules) {

            if (rule.isViolated(car)) {

                violatedRules.add(rule);

                violatedRulesCount.put(
                        rule.getName(),
                        violatedRulesCount.getOrDefault(rule.getName(), 0) + 1);
            }
        }

        if (violatedRules.isEmpty()) {
            return null;
        }

        Fine fine = new Fine(car, violatedRules);

        fine.print();

        history.add(fine);

        return fine;
    }

    public void getAllPossibleFines() {

        System.out.println("\nAll Issued Fines");

        if (history.isEmpty()) {
            System.out.println("No fines issued.");
            return;
        }

        for (Fine fine : history) {
            System.out.println(
                    fine.getCar().getPlateNumber()
                            + " -> "
                            + fine.getTotalAmount()
                            + " EGP");
        }
    }

    public void getAllViolatedRulesWithCount() {

        System.out.println("\nViolated Rules Count");

        if (violatedRulesCount.isEmpty()) {
            System.out.println("No violations.");
            return;
        }

        for (Map.Entry<String, Integer> entry : violatedRulesCount.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + " : "
                            + entry.getValue());
        }
    }
}