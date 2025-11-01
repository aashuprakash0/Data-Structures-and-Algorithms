package Stack;

import java.util.LinkedList;
import java.util.Queue;

public class queses {

	public static void main(String[] args) {
		// ***************************************************
		// FIFO - FIFO Data Structure . First in FIrst Out
		// 		  A Collection designed for holding elements prior to processing
		// 		  Linear data structure
		
		
		// 		add     = enqueue, offer()
		//		remove  = dequeue, poll()
		
		Queue<String>queue = new LinkedList<String>();
		queue.offer("Karen");
		queue.offer("Chad");
		queue.offer("Steve");
		queue.offer("Herald");
		
		//System.out.println(queue.peek());
		//System.out.println(queue.isEmpty());
		//System.out.println(queue.size());
		// System.out.println(queue.contains("Herald"));
		
		//queue.poll();
		//queue.poll();
		//queue.poll();
		//queue.poll();
		//queue.poll();
		System.out.println(queue);
		//Where are queue usefull?
		//1.Keyboard Buffer(letter should be appear on the screen in the order they are pressed)
		//2.Printer Queue (Print Job should be completed in order)
		//3.Used in LinkedLists,PriorityQueses,Breadth-First Search
	
	}
}
