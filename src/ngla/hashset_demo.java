package ngla;

import java.util.HashSet;
import java.util.TreeSet;
import java.util.Set;

/**
 * This class demonstrates the simplest way to create and use
 * a HashSet and a TreeSet in Java.
 */
public class hashset_demo {

    public static void main(String[] args) {

        // --- 1. Simple HashSet ---
        // A HashSet stores unique elements in an unordered way.
        // It's very fast for checking if an element exists.
        System.out.println("--- HashSet Example ---");
        Set<String> hashSet = new HashSet<>();

        // Adding elements
        hashSet.add("Red");
        hashSet.add("Green");
        hashSet.add("Blue");
        hashSet.add("Red"); // This duplicate element will be ignored

        // Printing the whole set (order is not guaranteed)
        System.out.println("HashSet contents: " + hashSet);

        System.out.println(); // For spacing

        // --- 2. Simple TreeSet ---
        // A TreeSet stores unique elements in a sorted order.
        System.out.println("--- TreeSet Example ---");
        Set<String> treeSet = new TreeSet<>();

        // Adding elements
        treeSet.add("Orange");
        treeSet.add("Apple");
        treeSet.add("Banana");

        // Printing the whole set (elements will be sorted alphabetically)
        System.out.println("TreeSet contents: " + treeSet);
    }
}

