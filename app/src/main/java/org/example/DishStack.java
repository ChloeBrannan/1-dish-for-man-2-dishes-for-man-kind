package org.example;

public class DishStack {
    private Dish[] storage;
    private int total;
    private int maxSize;

    public DishStack() {
        maxSize = 10;
        storage = new Dish[maxSize];
        total = 0;
    }

    public void push(Dish d) {
        if (total == maxSize) {
            System.out.println("The stack is full.");
        } else {
            storage[total] = d;
            total++;
        }
    }

    public Dish pop() {
        if (total == 0) {
            return null;
        }
        Dish temp = storage[total - 1];
        storage[total - 1] = null;
        total--;
        return temp;
    }

    public Dish peek() {
        if (total == 0) {
            return null;
        }
        return storage[total - 1];
    }

    public int size() {
        return total;
    }
}