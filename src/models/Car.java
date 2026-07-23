package models;

import java.time.LocalDateTime;

public class Car {

    public enum Type {
        PRIVATE,
        TRUCK,
        BUS
    }

    private String plateNumber;
    private LocalDateTime date;
    private Type type;
    private int speed;
    private boolean seatbeltFastened;

    public Car(String plateNumber,
            LocalDateTime date,
            Type type,
            int speed,
            boolean seatbeltFastened) {

        this.plateNumber = plateNumber;
        this.date = date;
        this.type = type;
        this.speed = speed;
        this.seatbeltFastened = seatbeltFastened;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public Type getType() {
        return type;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isSeatbeltFastened() {
        return seatbeltFastened;
    }
}