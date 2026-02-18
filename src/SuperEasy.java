import java.util.Arrays;
import java.util.List;

public class SuperEasy {

    public static void main(String[] args) {

        List<Integer> numberList = Arrays.asList(1,2,3,4,5);
        List<Integer> ansList =  numberList.stream().filter(n -> n % 2 ==0).map(n -> n * n).toList();
        System.out.println(ansList);
        long answer = numberList.stream().filter(n -> n%2 == 0 ).reduce(1, (a,b) -> a * b);
        System.out.println(answer);

        Integer maxElement = numberList.stream().max((a, b) -> b - a).get();
        System.out.println(maxElement);
    }
}
