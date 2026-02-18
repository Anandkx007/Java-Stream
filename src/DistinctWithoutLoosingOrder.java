/*

    Remove Duplicate from the list and reserve the order

 */

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctWithoutLoosingOrder {

    public static void main(String[] args) {

        List<String>  wordList = Arrays.asList("Banana", "Apple", "Orange", "Apple", "Banana");

        List<String> ans = wordList.stream().distinct().toList();
        System.out.println(ans);

    }


}
