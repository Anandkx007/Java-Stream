import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/*
       Merge 2 sorted list into a single sorted list.
 */
public class MergeTwoSortedStream {

     public static void main(String[] args) {

        List<Integer> list1 = Arrays.asList(1,6,7);
        List<Integer> list2 = Arrays.asList(2,3,6,7);

        List<Integer> answer = Stream.concat(list1.stream(), list2.stream()).sorted().toList();

        answer.forEach(System.out::println);

    }
}
