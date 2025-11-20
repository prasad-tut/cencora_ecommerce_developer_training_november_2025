package cencora.com.collection_example;

import java.time.LocalDate;

public class Ticket {
	private int id;
	private String description;
	private LocalDate raisedOn;
	
	public Ticket() {}

	public Ticket(int id, String description, LocalDate raisedOn) {
		super();
		this.id = id;
		this.description = description;
		this.raisedOn = raisedOn;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getRaisedOn() {
		return raisedOn;
	}

	public void setRaisedOn(LocalDate raisedOn) {
		this.raisedOn = raisedOn;
	}

	@Override
	public String toString() {
		return "Ticket [id=" + id + ", description=" + description + ", raisedOn=" + raisedOn + "]";
	}
	
//	@Override
//	public int hashCode() {
//		return 1;
//	}
//	
//	@Override
//	public boolean equals(Object o) {
//		Ticket ticket=(Ticket)o;
//		if(this.id==ticket.id && this.description.equals(ticket.description) && this.raisedOn.equals(ticket.raisedOn))
//			return true;
//		else
//			return false;
//	}
}
