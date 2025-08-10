package src.main.example2;

public class MyArrayListTest {
    public static void main(String[] args) {

        // inserting elements to arrayList
        MyArrayList<String> fruits = new MyArrayList<>();
        fruits.add("apple");
        fruits.add("lemon");
        fruits.add("banana");
        fruits.add("piece");
        fruits.add("cherry");

        // showing
        System.out.println(fruits);

        // remove by index
        fruits.remove(89);
        System.out.println(fruits);

        // setting element 
        fruits.set(2, "behi");
        System.out.println(fruits);
    }
}
