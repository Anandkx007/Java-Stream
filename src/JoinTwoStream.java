import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/*
        How to join two stream
 */
public class JoinTwoStream {

    public static void main(String[] args) {

        List<Integer> list1 = Arrays.asList(1, 8,6,7);
        List<Integer> list2 = Arrays.asList(2,3,6,7);

        Stream<Integer> answer = Stream.concat(list1.stream(), list2.stream()).sorted().distinct();

        answer.forEach(System.out::println);

    }
}
