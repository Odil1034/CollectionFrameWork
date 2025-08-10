package src.main.example1.models;

import java.util.Arrays;

public class AnimalHouse<M extends Animal> {

    private Object[] animals;
    private int index;

    public AnimalHouse(int capacity) {
        this.animals = new Object[capacity];
        this.index = 0;
    }

    public boolean add(M m) {
        if (index >= animals.length) {
            return false;
        }
        animals[index++] = m;
        return true;
    }

    public M get(int ind) {
        if (ind >= animals.length) {
            return null;
        }
        return (M) animals[ind];
    }


    public M getByID(String ID) {
        for (int i = 0; i < animals.length; i++) {
            M animal = (M) animals[i];
            if (animal.getID().equals(ID)) {
                return animal;
            }
        }
        return null;
    }

    public M update(M newM) {
        for (int i = 0; i < animals.length; i++) {
            M animal = (M) animals[i];
            if (newM.getID().equals(animal.getID())) {
                animals[i] = newM;
                return newM;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "AnimalHouse{" +
                "animals=" + Arrays.toString(animals) +
                ", index=" + index +
                '}';
    }

    public void delete(int ind) {
        if(ind < animals.length){
            animals[ind] = null;
        }
    }
}
