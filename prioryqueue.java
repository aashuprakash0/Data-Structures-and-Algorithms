package Stack;
import java.util.*;
public class prioryqueue {

	public static void main(String[] args) {
		//Priority Queue = A FIFO data Structure that serves elements
		//					with the highest priority first before
		//					elements with lower priority
		
		/*Queue<Double>queue = new PriorityQueue<>(Collections.reverseOrder());
		queue.offer(3.0);
		queue.offer(2.5);
		queue.offer(4.0);
		queue.offer(1.5);
		queue.offer(2.0);
		
		while(!queue.isEmpty()) {
			System.out.println(queue.poll());
		}*/
		Queue<String>queue = new PriorityQueue<>(Collections.reverseOrder());
		queue.offer("F");
		queue.offer("D");
		queue.offer("E");
		queue.offer("A");
		queue.offer("B");
		
		while(!queue.isEmpty()) {
			System.out.println(queue.poll());
		}
		
	}
}
