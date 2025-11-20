package cencora.com.collection_example;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TicketStreamAPI {

	public static void main(String[] args) {
		Set<Ticket> ticketCollection;
        ticketCollection=new HashSet<>();
		Ticket[]tickets=new Ticket[3];
        tickets[0]=new Ticket(101,"Maven project not getting created in Eclipse",LocalDate.of(2025, 11, 19));
        tickets[1]=new Ticket(120,"Plugin error in Eclipse IDE while creating Maven project",LocalDate.of(2025, 11, 19));
        tickets[2]=new Ticket(112,"Casual leave application",LocalDate.now());
        
        for(Ticket ticket:tickets)
        	ticketCollection.add(ticket);
        
        Stream<Ticket>stream=ticketCollection.stream();
//        Optional<Ticket>optional=stream
//        	//.filter(t->t.getDescription().contains("application"))
//        	//.map(t->t.getDescription().toUpperCase())
//        	//.sorted()
//        	.sorted((t1,t2)->t2.getDescription().compareTo(t1.getDescription()))
//        	.reduce((t1,t2)->t1);
//        	//.forEach(t->System.out.println(t));
//        System.out.println(optional.get());
//        List<Ticket>list=stream.collect(Collectors.toList());
//        System.out.println(list);        
	}

}
