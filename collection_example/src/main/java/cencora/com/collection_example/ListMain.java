package cencora.com.collection_example;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.TreeSet;

public class ListMain {

	public static void main(String[] args) {
		List<Ticket>list;
		//list=new ArrayList<>();
		list=new LinkedList<>();
		

        Ticket[]tickets=new Ticket[4];
        tickets[0]=new Ticket(101,"Maven project not getting created in Eclipse",LocalDate.of(2025, 11, 19));
        tickets[1]=new Ticket(120,"Plugin error in Eclipse IDE while creating Maven project",LocalDate.of(2025, 11, 19));
        tickets[2]=new Ticket(112,"Casual leave application",LocalDate.now());
        tickets[3]=new Ticket(120,"Plugin error in Eclipse IDE while creating Maven project",LocalDate.of(2025, 11, 19));
        
        for(Ticket ticket:tickets)
        	list.add(ticket);
		
        ListIterator<Ticket>it=list.listIterator();
        System.out.println("Iterate in forward direction");
        while(it.hasNext())
        	System.out.println(it.next());
        System.out.println("Iterate in reverse direction");
        while(it.hasPrevious())
        	System.out.println(it.previous());

	}
}