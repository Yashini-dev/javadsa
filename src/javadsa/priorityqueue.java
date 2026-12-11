package javadsa;
import java.util.PriorityQueue;

public class priorityqueue {
	public static void main(String[]args) {
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		pq.add(10);
		pq.add(20);
		pq.add(30);
		pq.remove();
		System.out.print("priority" + pq);
	}

}
