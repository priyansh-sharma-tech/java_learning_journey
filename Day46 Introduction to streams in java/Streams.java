import java.util.*;
import java.util.stream.Stream;
public class Streams {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList(List.of(5, 12, 7, 14));
            Stream<Integer> s = list.stream();
            s = s.filter(x -> x > 10);
            s = s.map(x -> x * 2);
            s.forEach(System.out::println); // answer -> 24, 28
        // Another way to do this-->
            list.stream()
            .filter(x -> x > 10)
            .map(x -> x * 2)
            .forEach(System.out::println); // answer -> 24, 28

        String[] arr = {"Aditya", "Tanisha", "Raghav"};
            Stream<String> dd = Arrays.stream(arr);
        
        Stream<Integer> v = Stream.of(1,2,3,4,5,6,7,8);

    }
}
