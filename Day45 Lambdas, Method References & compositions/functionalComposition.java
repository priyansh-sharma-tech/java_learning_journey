import java.util.function.Function;

public class functionalComposition {
    public static void main(String[] args) {
        // (x + 2)*3
        Function<Integer, Integer> equation = x -> ((x+2)*3);
            System.out.println(equation.apply(2));
        // here we can also do this instead-->
        Function<Integer, Integer> add2 = x -> x + 2;
        Function<Integer, Integer> multiply3 = x -> x * 3;
            int a = add2.apply(4); // f(x)
            int b = multiply3.apply(a); // g(x)
                System.out.println(b);
            // instead of int a, int b -->
            int ans = multiply3.apply(add2.apply(4)); // g(f(x))    
                System.out.println(ans);
            // hence the above code is also not properly readable.
            // so, therefore in function interface we have--> andThen() method.
            int ans2 = add2.andThen(multiply3).apply(2);
                System.out.println(ans2);
    }
}
