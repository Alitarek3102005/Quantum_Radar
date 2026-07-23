package com.quradar;

import com.quradar.core.QuRadar;
import com.quradar.model.CarType;
import com.quradar.model.RadarObservation;
import com.quradar.rule.SeatbeltRule;
import com.quradar.rule.SpeedLimitRule;
import com.quradar.rule.ViolationRule;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        List<ViolationRule> rules = List.of(
                new SpeedLimitRule(CarType.PRIVATE, 80, 300),
                new SpeedLimitRule(CarType.TRUCK, 60, 300),
                new SpeedLimitRule(CarType.BUS, 70, 300),
                new SeatbeltRule(100)
        );

        QuRadar quRadar = new QuRadar(rules);

        quRadar.process(new RadarObservation(
                "ABC1234", LocalDateTime.now(), CarType.PRIVATE, 94, false));

        System.out.println();

        quRadar.process(new RadarObservation(
                "TRK5566", LocalDateTime.now(), CarType.TRUCK, 75, true));

        System.out.println();

        quRadar.process(new RadarObservation(
                "BUS7788", LocalDateTime.now(), CarType.BUS, 65, true));

        System.out.println();
        System.out.println("All fines:");
        for (Map.Entry<String, Integer> fine : quRadar.getAllPossibleFines()) {
            System.out.println(fine.getKey() + " -> " + fine.getValue() + " EGP");
        }

        System.out.println();
        System.out.println("Violation counts:");
        for (Map.Entry<String, Integer> entry : quRadar.getAllViolatedRulesWithCount().entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
