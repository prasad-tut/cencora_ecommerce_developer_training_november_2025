package cencora.com.collection_example;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueMain {

	public static void main(String[] args) {
		Queue<Ticket>queue;
		queue=new PriorityQueue(new TicketComparator());
		
        Ticket[]tickets=new Ticket[4];
        tickets[0]=new Ticket(101,"Maven project not getting created in Eclipse",LocalDate.of(2025, 11, 19));
        tickets[1]=new Ticket(120,"Plugin error in Eclipse IDE while creating Maven project",LocalDate.of(2025, 11, 19));
        tickets[2]=new Ticket(112,"Casual leave application",LocalDate.now());
        tickets[3]=new Ticket(120,"Plugin error in Eclipse IDE while creating Maven project",LocalDate.of(2025, 11, 19));
        
        for(Ticket ticket:tickets)
        	queue.add(ticket);
        
        while(!queue.isEmpty())
        	System.out.println(queue.poll());

	}

}
