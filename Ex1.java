package optional;

import java.util.Optional;

public class Ex1 {

	public static void main(String[] args) {
	/*	String str=null;
		System.out.println(str.length());*/
		//Optional<String> str1=Optional.of("Kartik");
		Optional<String> str1=Optional.ofNullable(null);
		System.out.println(str1);
		//Optional<String> str1=Optional.empty();
		if(str1.isPresent()) {
			System.out.println(str1.get().length());
		}else {
			System.out.println("Name is Not Present");
		}

	}

}
