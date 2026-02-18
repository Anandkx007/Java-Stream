import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Hard {

    public static void main(String [] args){


        // 1. Find the most common first letter of name among all employee name
        List<Employee> employeeList = Arrays.asList(
                new Employee("Anand Singh", 200.0, "Eng"),
                new Employee("Aman Chauhan", 300.0, "Eng"),
                new Employee("Sundar Singh", 300.0, "HR"),
                new Employee("Rohit Kumar", 500.0, "Product")
        );

        System.out.println((employeeList.stream().map(Employee::getName).toList()
                .stream().map(s -> s.charAt(0)).peek(System.out::println).max(Character::compare)));

        char maxChar = employeeList.stream()
                .map(Employee::getName)
                .filter(Objects::nonNull)
                .filter(s -> !s.isEmpty())
                .map(s -> s.charAt(0))
                        .collect(Collectors.
                                groupingBy(Function.identity(), Collectors.counting())).
                entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();

        System.out.println(maxChar);

        // 2. Given an list of integer, compute the average of every 3 window size element
        List<Integer> integerList = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        int window = 3;
        System.out.println(IntStream.range(0, integerList.size() - window + 1)
                .mapToObj(i -> integerList.subList(i, i + window))
                .map(w -> w.stream().mapToInt(Integer::intValue).average().orElse(0.0)).toList());

        // 3. Find the largest word in a sentence ignoring case and punctuation.

        String sentence = "Anand is a very Anand Intelligent! % Boy is Anand Punctual Aeroplane Anand Intelligent";

        System.out.println(Arrays.stream(sentence.toLowerCase().replaceAll("[^a-z\\s]", "").split(" ")).filter(
                s-> !s.isEmpty()).max(Comparator.comparing(String::length)).orElse("")
        );


        // 4. Find the top 3 most frequent element in a sentence

        System.out.println(
                Arrays.stream(sentence.toLowerCase()
                                .replaceAll("[^a-z\\s]", "")
                                .split(" "))
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.groupingBy(s -> s, Collectors.counting()))
                        .entrySet()
                        .stream()
                        .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                        .toList().stream().limit(3).collect(Collectors.toList())
        );





    }
}
