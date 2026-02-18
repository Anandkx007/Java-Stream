import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Intermediate {

    public static void main(String[] args) {


        // 1. Sort list of employee by salary
        List<Employee> employeeList = Arrays.asList(
                new Employee("Anand", 200.0, "Eng"),
                new Employee("Aman", 300.0, "Eng"),
                new Employee("Ayush", 300.0, "HR"),
                new Employee("Abhishek", 500.0, "Product")
        );

        System.out.println(employeeList.stream()
                .sorted(Comparator.comparing(Employee::getSalary, Comparator.reverseOrder()))
                .toList());


        // 2. Calculate average age of a list of person using java stream

        List<Person> personList = Arrays.asList(new Person("Anand", 27),
                new Person("Aman", 28),
                new Person("Aayush", 30));

        System.out.printf("%.3f%n", personList.stream().mapToInt(Person::getAge).average().orElse(0.0));


        // 3. Partition number in odd or even list

        List<Integer> list = Arrays.asList(1,2,35,3,4,5,6,6,7,10,15,15,8,9,10);

        Map<Boolean, List<Integer>> ansMap = list.stream().collect(Collectors.partitioningBy(n -> n %2 == 0));

        System.out.println(ansMap.get(true));
        System.out.println(ansMap.get(false));

        //4. Group a list of name by there name length

        List<String> nameList= Arrays.asList("Anand", "Aman", "Ayush", "Abhishek", "Sumit");

        System.out.println(nameList.stream().collect(Collectors.groupingBy(String::length)));

        //5. Count occurrences of each element in list
        System.out.println(list.stream().collect(Collectors.groupingBy(
                Function.identity(), Collectors.counting()
        )));

        //6. Calculate the average salary of every department;
        System.out.println(employeeList.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.averagingDouble(Employee::getSalary))));


        // 7. Get highest paid employee by dept
        System.out.println(employeeList.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.maxBy(Comparator.comparing(Employee::getSalary)))));


        // 8. Find All department with more than 1 employee
        System.out.println(employeeList.stream().collect(Collectors.groupingBy(Employee::getDept,LinkedHashMap::new, Collectors.counting())).entrySet().stream().filter(e -> e.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList()));


        //9. Find dept with highest average of salary

        System.out.println(employeeList.stream().collect(Collectors.groupingBy(Employee::getDept, LinkedHashMap::new , Collectors.averagingDouble(Employee::getSalary))).entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).get());


        //10. Find the most frequent character in string

        String s = "anand singh chauhan";
        System.out.println(s.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().max(Comparator.comparing(Map.Entry::getValue)).orElseThrow().getValue());


        //11. Find first non repeating character

        System.out.println(s.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new ,Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() > 1).findFirst().orElseThrow().getKey());


    }
}
