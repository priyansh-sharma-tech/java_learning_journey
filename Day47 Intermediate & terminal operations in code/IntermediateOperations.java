import java.util.*;
import java.util.stream.Stream;
public class IntermediateOperations {
    public static void main(String[] args) {
            // Intermediate functions/Operations.
        List<Integer> list = new ArrayList<>(List.of(11,34,1,13,24,34,13));
            list.stream()
                .filter(x -> x > 10)// it takes predicate in it.
                .map(x -> x * 2)// it takes function functional interface in it.
                .peek(System.out::println)// it enters in pipeline and looks the values.
                .sorted()//its stateful function, isko sabhi elements chahiye.
                .sorted((a,b) -> b-a) // its descending order, it takes a comparator in it.
                .distinct()// it removes repeated values just like set.
                //.skip(1) // skip the first digit.
                .forEach(System.out::println);
        List<List<Integer>> list2 = List.of(
            List.of(1, 2),
            List.of(3, 4)
        );
            list2.stream()
                .flatMap(x -> x.stream())// ye puri collection ko flat krke ground level pr lata ha.
                .map(x -> x * 2)
                .forEach(System.out::println);
        //infinite stream-->
        Stream.iterate(1, x -> x+1) // this is a infinite stream.
            .limit(14) // infinite stream ko limit krti ha.
            .skip(4) // first 4 digits skip ho jayge.
            .forEach(System.out::println);    
    }
}
