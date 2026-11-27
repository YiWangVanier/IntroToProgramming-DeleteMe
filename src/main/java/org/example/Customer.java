package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@EqualsAndHashCode
@Getter
public class Customer {
    private String id;
    @Setter String name;
    private ArrayList<Dish> dishes;

    private static int nextId = 1;

    public Customer(String name, ArrayList<Dish> dishes) {
        this.id = String.format("%04d", nextId++);
        this.name = name;
        this.dishes = dishes;
    }


    public double calcTotalPrice() {
        double sum = 0;

        for (Dish dish : dishes) {
            sum += dish.calcPrice();
        }

        return sum;
    }

    public double minPrice() {
        double min = Double.MAX_VALUE;
        for (Dish dish : dishes) {
            if (dish.calcPrice() < min) {
                min = dish.calcPrice();
            }
        }

        return min;
    }

    public double maxPrice() {
        double max = Double.MIN_VALUE;
        for (Dish dish : dishes) {
            if (dish.calcPrice() > max) {
                max = dish.calcPrice();
            }
        }

        return max;
    }

    public void orderDish(Dish dish) {
        dishes.add(dish);
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", dishes=" + dishes +
                ", total price=" + calcTotalPrice() +
                ", min price=" + minPrice() +
                ", max price=" + maxPrice() +
                '}';
    }
}
