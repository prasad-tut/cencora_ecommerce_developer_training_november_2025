package exceptionhandling;

import java.time.LocalDate;

class InvalidTicketException extends RuntimeException{
	public InvalidTicketException(String message) {
		super(message);
	}
}

class Ticket{
	void raiseTicket(String description, LocalDate date) {
		if(date.isAfter(LocalDate.now()))
			throw new InvalidTicketException("Ticket is invalid because it contains invalid date");
		else
			System.out.println("Ticket raised");
	}
}

public class ThrowExample {
	public static void main(String[] args) {
		new Ticket().raiseTicket("Charging point is not working in training room", LocalDate.of(2025, 11, 20));
	}
}



