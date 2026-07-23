package com.quradar.rule;

import com.quradar.model.RadarObservation;
import com.quradar.model.Violation;
import java.util.Optional;

public final class SeatbeltRule implements ViolationRule {

    private static final String RULE_NAME = "SEATBELT_NOT_FASTENED";
    private static final String DESCRIPTION = "Seatbelt not fastned";

    private final int fee;

    public SeatbeltRule(int fee) {
        this.fee = fee;
    }

    @Override
    public Optional<Violation> evaluate(RadarObservation observation) {
        if (observation.isSeatbeltFastened()) {
            return Optional.empty();
        }
        return Optional.of(new Violation(RULE_NAME, DESCRIPTION, fee));
    }
}
