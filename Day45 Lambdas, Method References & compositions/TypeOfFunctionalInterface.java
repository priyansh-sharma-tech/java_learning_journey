import java.util.function.*;
import java.util.*;
public class TypeOfFunctionalInterface {
    public static void main(String[] args) {
    Function<Integer, Integer> square = x -> x + x; // here we create the body of the Abstract method Function Interface.
        System.out.println(square.apply(5));
    Consumer<Integer> print = x -> System.out.println(x);
        print.accept(5); // hence 7 is printed on console. 
    Supplier<Double> randomValue = () -> Math.random();
        System.out.println(randomValue.get()); // ther is a random value printed on screen
    Predicate <Integer> testing = (x) -> x % 2 == 0;
        System.out.println(testing.test(5)); // here the answer will --> False;
    List<Integer> list = new ArrayList<> (List.of(1,2,3,4,5,6,7,8,9,0));
        // for (Integer i : list){
        //     System.out.println(i);
        // }
    // for loop ki jagah hum LAMBDAS ko bhi use kr skete ha, kuki list me hum automatically Iterable interface ko use krte ha,
    // or iterable interface me ek functional method ha,
    // forEach();--> this internaly use consumer interface, hence consumer use accept, & it consumes.
        list.forEach(x -> System.out.println(x));// this forEach() internally use the for looop to perform action.
    // METHOD REFRENCE--> above code can be replaced by method refrence to perform action.
        list.forEach(System.out::println);
    }
}
