package cencora.com.collection_example;

import java.time.LocalDate;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class SimpleFI {
	public static void main(String[] args) {
//		Supplier<Ticket>supplier=()-> {
//			var id=123;
//			var description="Google form not opening using credential";
//			var raisedOn=LocalDate.now();
//			return new Ticket(id, description, raisedOn);
//		};
//		System.out.println(supplier.get());
		
		Supplier<String>supplier=()->"Hello, I am supplier";
		System.out.println(supplier.get());
		
		Consumer<String>consumer=(name)->{System.out.println("Hello consumer, "+name);};
		consumer.accept("Prasad");
		
		BiConsumer<String, String>biconsumer=(name1, name2)->{System.out.printf("\nHello consumers, %s, %s ",name1,name2);};
		biconsumer.accept("Prasad","Prathmesh");
	}
}