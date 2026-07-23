package com.quradar.core;

import com.quradar.model.Fine;
import com.quradar.model.RadarObservation;
import com.quradar.model.Violation;
import com.quradar.rule.ViolationRule;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class QuRadar {

    private final List<ViolationRule> rules;
    private final List<Fine> issuedFines = new ArrayList<>();
    private final Map<String, Integer> violationCounts = new LinkedHashMap<>();

    public QuRadar(List<ViolationRule> rules) {
        this.rules = List.copyOf(rules);
    }

    public void process(RadarObservation observation) {
        List<Violation> violations = new ArrayList<>();

        for (ViolationRule rule : rules) {
            Optional<Violation> violation = rule.evaluate(observation);
            violation.ifPresent(violations::add);
        }

        if (violations.isEmpty()) {
            return;
        }

        Fine fine = new Fine(observation.getPlateNumber(), violations);
        fine.print();

        issuedFines.add(fine);
        trackViolationCounts(violations);
    }

    private void trackViolationCounts(List<Violation> violations) {
        for (Violation violation : violations) {
            violationCounts.merge(violation.getRuleName(), 1, Integer::sum);
        }
    }
    public List<Map.Entry<String, Integer>> getAllPossibleFines() {
        List<Map.Entry<String, Integer>> result = new ArrayList<>();
        for (Fine fine : issuedFines) {
            result.add(Map.entry(fine.getPlateNumber(), fine.getTotalAmount()));
        }
        return result;
    }
    public Map<String, Integer> getAllViolatedRulesWithCount() {
        return Map.copyOf(violationCounts);
    }
}
