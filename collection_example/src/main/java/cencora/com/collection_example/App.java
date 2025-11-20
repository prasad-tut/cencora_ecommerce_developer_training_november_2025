package cencora.com.collection_example;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Supplier;

public class App {
    public static void main( String[] args ){
        Set<Ticket> ticketCollection;
        //ticketCollection=new HashSet<>();
        //ticketCollection=new LinkedHashSet<>();
        ticketCollection=new TreeSet<>(new TicketComparator()).descendingSet();
        
        Ticket[]tickets=new Ticket[4];
        tickets[0]=new Ticket(101,"Maven project not getting created in Eclipse",LocalDate.of(2025, 11, 19));
        tickets[1]=new Ticket(120,"Plugin error in Eclipse IDE while creating Maven project",LocalDate.of(2025, 11, 19));
        tickets[2]=new Ticket(112,"Casual leave application",LocalDate.now());
        tickets[3]=new Ticket(120,"Plugin error in Eclipse IDE while creating Maven project",LocalDate.of(2025, 11, 19));
        
        for(Ticket ticket:tickets)
        	ticketCollection.add(ticket);
        
        //System.out.println(ticketCollection);
        
        //traverse using adv for loop
//        for(Ticket ticket:ticketCollection)
//        	System.out.println(ticket);
        
        //traverse using Iterator
        Iterator<Ticket>it=ticketCollection.iterator();
        while(it.hasNext()) {
        	Ticket ticket=it.next();
        	System.out.println(ticket);
        }
        
    }
}
