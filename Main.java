import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
	System.out.println("==========Lambdas=======");
    ArrayList<Integer> numbers = new ArrayList<Integer>();
    numbers.add(35);
    numbers.add(48);
	numbers.add(42);
    numbers.add(15);
    numbers.add(18);
    numbers.forEach( (x) -> { System.out.println(x); } );
	numbers.forEach(n -> { if (n == 42) System.out.println("Found 42");
							 });
  }
}