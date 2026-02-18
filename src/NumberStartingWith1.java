/*

    Remove Duplicate from the list and reserve the order

 */

import java.util.Arrays;
import java.util.List;

public class NumberStartingWith1 {

    public static void main(String[] args) {

        List<Integer> wordList = Arrays.asList(1,100,30,21,22,100);
        List<Integer> integerList= wordList.stream()
                .filter((Integer i) -> String.valueOf(i).startsWith("1")).toList();
        System.out.println(integerList);

    }


}
