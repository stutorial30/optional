package optional;

import java.util.Optional;

public class Ex2 {

	public static void main(String[] args) {
		
		Optional<String> str1=Optional.ofNullable("JAVA");
		
		if(str1.isEmpty()) {
			System.out.println("Name is not Available");
		}else {
			String name=str1.get();
			System.out.println(name);
			System.out.println(str1);
		}
		
	//create a optional string str reverse string if present else print msg "str not available"
		if (str1.isPresent()) {
            String str = str1.get();
            System.out.println("Reverse String: " +new StringBuilder(str).reverse().toString());
        } else {
            System.out.println("str not available");
        }
		
	/*	Optional<String> str = Optional.ofNullable(null);
		System.out.println(str.orElse("string not available"));*/
		
		Optional<Integer> n = Optional.empty();
		System.out.println(n.orElseThrow(()->new RuntimeException("value is absent")));	
		
		/*Optional<String> str = Optional.ofNullable(null);
		System.out.println(str.orElseGet(()->"string not available"));*/
		
	}
}
