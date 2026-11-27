package optional;

import java.util.Optional;

public class Ex3 {
	
	public static void main(String[] args) {
		
		Optional<Integer> number = Optional.ofNullable(20);
	
		//Optional<Integer>result=number.filter(n->n%2==0);
	    //result.ifPresent(System.out::println);
		
	//check whether number is even if even cal the square for number and print
		number.filter(n -> n % 2 == 0)
		      .map(n -> n * n)
		      .ifPresent(System.out::println);
	}

}
