import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Easy {

    public static void main(String[] args) {

        //1. Find all distinct from a list (remove duplicate elements)
        List<Integer> numList = List.of(1,2,3,2,3,45,23,45);
        List<Integer> ansList = numList.stream().distinct().toList();
        System.out.println(ansList);


        //2. Find average of all integer in given list of integer
        double ans = numList.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        System.out.println(ans);


        //3. Sort a list of integer in asc and desc order
        List<Integer> ascSortedList = numList.stream().sorted().toList();
        List<Integer> descSortedList = numList.stream().sorted((a, b) -> b - a).toList();
        System.out.println(ascSortedList);
        System.out.println(descSortedList);

        //4. Count how many strings start with a specific letter ("A")
        List<String> stringList = List.of("Apple", "Banana", "Avocado", "Orange");
        System.out.println(stringList.stream().filter(s -> s.startsWith("A")).count());

        //5. Join all strings in a list into a single comma-separated string
        System.out.println(stringList.stream().reduce( (a,b)-> a + "," + b).orElse(""));
        System.out.println(stringList.stream().collect(Collectors.joining(",","[", "]" )));

        // 6. Check if all elements are positive numbers.
        System.out.println(numList.stream().allMatch(n -> n > 0));

        // 7. Check if any number is divisible by 3
        System.out.println(numList.stream().anyMatch(n -> n % 3 == 0));

        //8. Flatten the list of list

        List<List<Integer>> stringListList = Arrays.asList(
                Arrays.asList(1, 2,3,4),
                Arrays.asList(5,6,7,8),
                Arrays.asList(9,10,11,12));

        System.out.println(stringListList.stream().map(
                innerList -> innerList.stream().filter(x -> x%2==0).count()).toList());


        // 9. Find the first non-empty string in a list

        List<String> emptyAlsoString = List.of( "","","Apple", "Banana", "Avocado", "Orange", "");
        System.out.println(emptyAlsoString.stream().filter(s -> !s.isEmpty()).findFirst().orElse(""));

        //10. Find the second highest in in list of string
        System.out.println(numList.stream().distinct().sorted((a,b)-> b-a).skip(2).findFirst().orElse(-1));




    }
}
