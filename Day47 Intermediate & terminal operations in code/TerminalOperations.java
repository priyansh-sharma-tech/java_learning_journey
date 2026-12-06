import java.util.*;
import java.util.stream.Collectors;
public class TerminalOperations {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(1,13,11,9));
            list.stream()
                .map(x -> x + 1)
                .forEach(System.out::println);// similarly .forEachOrdered will work.
        List<Integer> list2 = new ArrayList<>(List.of(1,13,11,9));
            List<Integer> list3 = list2.stream()
                .map(x -> x + 1)
                .toList(); // converts stream ----> list, this will be immutable list.
                    System.out.println(list3);
        List<Integer> list4 = new ArrayList<>(List.of(1,13,11,9));
            List<Integer> list5 = list2.stream()
                .map(x -> x + 1)
                .collect(Collectors.toList()); // this is a mutable list.
                list5.add(23);// hence 23 is added in list.
                    System.out.println(list5);
        List<Integer> list6 = new ArrayList<>(List.of(1,12,11,9));
            Optional<Integer> sum = list6.stream()
                .reduce((a,b) -> a + b);
                    System.out.println(sum.get());
        // if we don't want optional.
            int sum2 = list6.stream()
                .reduce(1, (a,b) -> a*b);
                    System.out.println(sum2);
            long num = list6.stream()
                .filter(x -> x > 7)
                .count(); // it will count the values in the particular streams.
                    System.out.println(num);
            Optional<Integer> find = list6.stream()
                .filter(x -> x > 7)
                .findFirst(); // it will return the first value which fulfils the all conditions.
                // similar we have .findAny().
                    System.out.println(find.get());
            boolean match = list6.stream()
                .filter(x -> x > 6)
                .anyMatch(x -> x % 2 == 0); // is there any value that matches the condition.
                //.allMatch(x -> x % 2 == 0);
                //.noneMatch(x -> x % 2 == 0);
                    System.out.println(match);
    }
}
