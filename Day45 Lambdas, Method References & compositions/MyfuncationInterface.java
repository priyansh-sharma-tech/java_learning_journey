public class MyfuncationInterface {
    public static void main(String[] args) {
            //Calculator c = new Addition(); // also don't need this while using LAMBDA EXPRESSION.
            Calculator c = (a,b) -> a + b; // logic of LAMBDA
            print(4, 5, c); // LAMBDA EXPRESSION--> C PASS krne ki jagah mene lambda pass kiya.
    }
    public static void print(int a, int b, Calculator c){
        System.out.println(c.calculate(a,b));
    }
}
@FunctionalInterface
interface Calculator {
    int calculate (int a, int b);
}
// we don't need this implementaiton while using lAMBDA EXPRESSION.
    // class Addition implements Calculator{
    //     @Override 
    //     public int calculate (int a, int b) {
    //         return a + b; 
    //     }
    // }