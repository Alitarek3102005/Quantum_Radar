package com.quradar.model;

import java.time.LocalDateTime;
import java.util.Objects;
public final class RadarObservation {

    private final String plateNumber;
    private final LocalDateTime date;
    private final CarType carType;
    private final double speed;
    private final boolean seatbeltFastened;

    public RadarObservation(String plateNumber, LocalDateTime date, CarType carType,
                             double speed, boolean seatbeltFastened) {
        this.plateNumber = Objects.requireNonNull(plateNumber, "plateNumber is required");
        this.date = Objects.requireNonNull(date, "date is required");
        this.carType = Objects.requireNonNull(carType, "carType is required");
        this.speed = speed;
        this.seatbeltFastened = seatbeltFastened;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public CarType getCarType() {
        return carType;
    }

    public double getSpeed() {
        return speed;
    }

    public boolean isSeatbeltFastened() {
        return seatbeltFastened;
    }
}
