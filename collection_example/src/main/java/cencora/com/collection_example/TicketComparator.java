package cencora.com.collection_example;

import java.util.Comparator;

public class TicketComparator implements Comparator<Ticket>{
	@Override
	public int compare(Ticket ticket1, Ticket ticket2) {
//		if(ticket1.getId()<ticket2.getId())
//			return -1;
//		else if(ticket1.getId()>ticket2.getId())
//			return 1;
//		else
//			return 0;
		
//		if(ticket1.getDescription().compareTo(ticket2.getDescription())<1)
//			return -1;
//		else if(ticket1.getDescription().compareTo(ticket2.getDescription())>1)
//			return 1;
//		else
//			return 0;
		
		//compare entire object (all the fields)
		int id_diff=ticket1.getId()-ticket2.getId();
		if(id_diff!=0)return id_diff;
		
		int desc_diff=ticket1.getDescription().compareTo(ticket2.getDescription());
		if(desc_diff!=0)return desc_diff;
		
		//int date_diff=ticket1.getRaisedOn().compareTo(ticket2.getRaisedOn());
		//if(date_diff!=0) return date_diff;
		
		return ticket1.getRaisedOn().compareTo(ticket2.getRaisedOn());
	}
}