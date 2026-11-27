package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@EqualsAndHashCode
@Getter
public class Dish {
    private String id;
    @Setter private String name;
    @Setter private double basePrice;
    @Setter Size size;

    private static int nextId = 1;

    public enum Size {
        SMALL, MEDIAN, LARGE
    }

    public Dish(String name, double basePrice, Size size) {
        this.id = String.format("%04d", nextId++);
        this.name = name;
        this.basePrice = basePrice;
        this.size = size;
    }

    public double calcPrice() {
        return switch (size) {
            case SMALL -> basePrice * 0.8;
            case MEDIAN -> basePrice * 1;
            default -> basePrice * 1.2;
        };
    }

    @Override
    public String toString() {
        return "Dish{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", basePrice=" + basePrice +
                ", size=" + size +
                ", price=" + calcPrice() +
                '}';
    }
}
