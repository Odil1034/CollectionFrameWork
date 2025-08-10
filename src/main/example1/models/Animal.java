package src.main.example1.models;

import java.util.UUID;

public abstract class Animal {

    private String ID;

    public Animal() {
        this.ID = UUID.randomUUID().toString();
    }

    public String getID() {
        return ID;
    }
}
