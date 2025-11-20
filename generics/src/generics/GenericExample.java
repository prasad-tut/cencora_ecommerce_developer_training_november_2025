package generics;

class Ticket<T>{
	void raise(T arg1) {
		System.out.println(arg1);
	}
}

public class GenericExample {
	public static void main(String[] args) {
		Ticket<String> t1=new Ticket<String>();
		Ticket<Integer> t2=new Ticket<>();
		Ticket<Boolean> t3=new Ticket<>();
		
		t1.raise("issue raised: service module cannot call repo methods");
		t2.raise(101);
		t3.raise(true);
	}
}
