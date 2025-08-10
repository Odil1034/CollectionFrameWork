package src.main.example2;

import java.util.Arrays;

public class MyArrayList<T> {

    private Object[] elements; // Generic massiv (Object turida)
    private int size = 0;   // count of current elements (hozirgi elementlar soni)
    private static final int DEFAULT_CAPACITY = 10;  // default capacity of ArrayList

    /**
     * Constructor
     */
    public MyArrayList() {
        elements = new Object[DEFAULT_CAPACITY];
    }

    /**
     * Elementlar qo'shish (oxiriga)
     */
    public boolean add(T element) {
        growCapacity();
        elements[size++] = element;
        return true;
    }

    /**
     * Indeks bo‘yicha olish
     */
    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) elements[index];
    }

    /**
     * Set element by index
     */
    public void set(int index, T element) {
        checkIndex(index);
        elements[index] = element;
    }

    /**
     * Remove element by index
     */
    public void remove(int index) {
        checkIndex(index);
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[--size] = null; // Garbage collector uchun
    }

    /**
     * Current size of ArrayList
     */
    public int size() {
        return size;
    }

    /**
     * Growing method ArrayList capacity automatically
     */
    private void growCapacity() {
        if (size == elements.length) {
            int newArrayLength = size * 3 / 2 + 1;
            Object[] newArray = new Object[newArrayLength];
            System.arraycopy(elements, 0, newArray, 0, newArrayLength);
        }
    }

    /**
     * Method for checking input index
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    /**
     * Showing ArrayList as simple array
     * @value size - current size of ArrayList
     */
    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(elements, size)) + "   size=" + size;
    }
}
