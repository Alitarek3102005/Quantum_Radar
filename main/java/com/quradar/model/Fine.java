package com.quradar.model;

import java.util.Collections;
import java.util.List;

public final class Fine {

    private static final String CURRENCY = "EGP";

    private final String plateNumber;
    private final List<Violation> violations;

    public Fine(String plateNumber, List<Violation> violations) {
        this.plateNumber = plateNumber;
        this.violations = Collections.unmodifiableList(violations);
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public List<Violation> getViolations() {
        return violations;
    }

    public int getTotalAmount() {
        return violations.stream().mapToInt(Violation::getFee).sum();
    }
    public void print() {
        System.out.println("Traffic for car " + plateNumber);
        System.out.println("Total amount: " + getTotalAmount() + " " + CURRENCY);
        System.out.println("Violations:");
        for (Violation violation : violations) {
            System.out.println("- " + violation.getDescription() + " : " + violation.getFee() + " " + CURRENCY);
        }
    }
}
