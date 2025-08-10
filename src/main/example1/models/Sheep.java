package src.main.example1.models;

public class Sheep extends Animal {

    private String sheepName;

    public Sheep(String sheepName) {
        this.sheepName = sheepName;
    }

    public String getSheepName() {
        return sheepName;
    }

    public void setSheepName(String sheepName) {
        this.sheepName = sheepName;
    }

    @Override
    public String toString() {
        return "Sheep{" +
                "sheepName='" + sheepName + '\'' +
                '}';
    }
}
