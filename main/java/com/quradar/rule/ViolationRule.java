package com.quradar.rule;

import com.quradar.model.RadarObservation;
import com.quradar.model.Violation;
import java.util.Optional;

public interface ViolationRule {
    Optional<Violation> evaluate(RadarObservation observation);
}
