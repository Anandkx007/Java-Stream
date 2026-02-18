/*

    Debug Using .peek()

 */

import java.util.Arrays;
import java.util.List;

public class DebugUsingPeek {

    public static void main(String[] args) {

        List<String> words = Arrays.asList("Banana", "Apple", "Avocado", "Orange");

        List<String> ans = words.stream()
                .peek(System.out::println)
                .filter((String i) -> i.startsWith("A"))
                .map(String::toUpperCase)
                .toList();

        System.out.println(ans);


    }



}
