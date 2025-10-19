package ngla;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * This class demonstrates the simplest way to create and use
 * an ArrayList and a LinkedList in Java.
 */
public class linked_list_demo {

    public static void main(String[] args) {

        // --- 1. Simple ArrayList ---
        // An ArrayList stores elements in a resizable array.
        System.out.println("--- ArrayList Example ---");
        List<String> arrayList = new ArrayList<>();

        // Adding elements
        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Cherry");

        // Printing the whole list
        System.out.println("ArrayList contents: " + arrayList);

        System.out.println(); // For spacing

        // --- 2. Simple LinkedList ---
        // A LinkedList stores elements in a chain-like structure.
        System.out.println("--- LinkedList Example ---");
        List<String> linkedList = new LinkedList<>();

        // Adding elements
        linkedList.add("Dog");
        linkedList.add("Cat");
        linkedList.add("Horse");

        // Printing the whole list
        System.out.println("LinkedList contents: " + linkedList);
    }
}


