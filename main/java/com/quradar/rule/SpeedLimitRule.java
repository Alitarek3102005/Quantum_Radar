package com.quradar.rule;

import com.quradar.model.CarType;
import com.quradar.model.RadarObservation;
import com.quradar.model.Violation;
import java.util.Objects;
import java.util.Optional;
public final class SpeedLimitRule implements ViolationRule {

    private static final String RULE_NAME = "SPEED_LIMIT_EXCEEDED";

    private final CarType carType;
    private final double maxSpeed;
    private final int fee;

    public SpeedLimitRule(CarType carType, double maxSpeed, int fee) {
        this.carType = Objects.requireNonNull(carType);
        this.maxSpeed = maxSpeed;
        this.fee = fee;
    }

    @Override
    public Optional<Violation> evaluate(RadarObservation observation) {
        if (observation.getCarType() != carType) {
            return Optional.empty();
        }
        if (observation.getSpeed() <= maxSpeed) {
            return Optional.empty();
        }

        String description = String.format("speed of %.0f exceeded max allowed %.0f",
                observation.getSpeed(), maxSpeed);
        return Optional.of(new Violation(RULE_NAME, description, fee));
    }
}
