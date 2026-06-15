import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsDemo {

    public static void main(String[] args) {

        // Create a list of integers
        List<Integer> numbers = new ArrayList<>();

        numbers.add(45);
        numbers.add(12);
        numbers.add(78);
        numbers.add(34);
        numbers.add(5);
        numbers.add(90);

        System.out.println("Original List: " + numbers);

        // Sort in ascending order
        Collections.sort(numbers);
        System.out.println("Ascending Order: " + numbers);

        // Sort in descending order
        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("Descending Order: " + numbers);

        // Find minimum element
        int min = Collections.min(numbers);
        System.out.println("Minimum Element: " + min);

        // Find maximum element
        int max = Collections.max(numbers);
        System.out.println("Maximum Element: " + max);
    }
}