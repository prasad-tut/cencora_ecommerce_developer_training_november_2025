package innerclasses;

import java.time.LocalDate;

@FunctionalInterface
interface Ticket{
	String raise(String description);
}

public class AnonymousClass {
	public static void main(String[] args) {
		Ticket ticket=(description)->String.format("Details: %s on %s",description,LocalDate.now());
		System.out.println(ticket.raise("API end point is incorrect"));
	}
}
