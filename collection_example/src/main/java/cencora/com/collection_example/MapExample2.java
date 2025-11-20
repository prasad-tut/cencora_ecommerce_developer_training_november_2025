package cencora.com.collection_example;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapExample2 {

	public static void main(String[] args) {
		Map<Integer, Ticket>ticketMap=new HashMap<>();

		//ticket array
		Ticket[]tickets=new Ticket[4];
        tickets[0]=new Ticket(101,"Maven project not getting created in Eclipse",LocalDate.of(2025, 11, 20));
        tickets[1]=new Ticket(120,"Plugin error in Eclipse IDE while creating Maven project",LocalDate.of(2025, 11, 19));
        tickets[2]=new Ticket(112,"Casual leave application",LocalDate.now());
        tickets[3]=new Ticket(120,"Plugin error in Eclipse IDE while creating Maven project",LocalDate.of(2025, 11, 19));
        
        //adding ticket array to map
        for(Ticket ticket:tickets)
        	ticketMap.put(ticket.hashCode(), ticket);
        
        //find the count of tickets raised today
        Set<Integer>keys=ticketMap.keySet();
        int count=0;
        for(Integer key:keys) {
        	if(ticketMap.get(key).getRaisedOn().equals(LocalDate.now()))
        		count++;
        }
        System.out.println("No of tickets raised today: "+count);
	}

}
