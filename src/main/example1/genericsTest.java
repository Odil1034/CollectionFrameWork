package src.main.example1;

import src.main.example1.models.AnimalHouse;
import src.main.example1.models.Cat;
import src.main.example1.models.Dog;
import src.main.example1.models.Horse;

public class genericsTest {

    public static void main(String[] args) {

        Cat cat = new Cat("Momiqvoy");
        Cat cat2 = new Cat("Paxmoqvoy");

        Dog dog = new Dog("Reks");
        Dog dog2 = new Dog("Rokki");

        Horse horse = new Horse("Tulpor");
        Horse horse2 = new Horse("Tulpor2");
        Horse horse3 = new Horse("Tulpor3");


        AnimalHouse<Horse> house = new AnimalHouse<>(5);
        house.add(horse);
        house.add(horse2);
        house.add(horse3);

        //  get By horse ID
        String id = horse3.getID();
        house.getByID(id);

        // update Horse
        horse.setHorseName("Tulpor1");
        house.update(horse);

        // delete
        System.out.println(house);
        house.delete(2);


        System.out.println(house);


    }
}
