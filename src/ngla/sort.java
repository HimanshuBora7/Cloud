package ngla;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class sort {

    public static void main(String[] args) {

        // 1. Create a List of Strings.
        List<String> fruits = new ArrayList<>();
        fruits.add("Banana");
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Grapes");
        fruits.add("Cherry");

        // 2. Print the list in its original order.
        System.out.println("Original list of fruits: " + fruits);

        // 3. Use Collections.sort() to sort the list alphabetically.
        // This method sorts the list in place.
        Collections.sort(fruits);

        // 4. Print the list after it has been sorted.
        System.out.println("Sorted list of fruits:   " + fruits);
    }
}

