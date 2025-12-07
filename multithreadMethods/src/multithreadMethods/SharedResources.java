package multithreadMethods;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResources {
   Queue<Integer> sharedBuffer;
   int bufferSize;
   
   public SharedResources(int bufferSize) {
	   this.bufferSize=bufferSize;
	   sharedBuffer=new LinkedList<Integer>();
   }
   
   public synchronized void produce(int item) throws Exception{
	   System.out.println("Producer Thread "+Thread.currentThread().getName());
	   while(bufferSize==sharedBuffer.size()) {
		   System.out.println("buffer is full,Waiting for Consumer");
		   wait();
	   }
	   sharedBuffer.add(item);
	   System.out.println("Produced item "+ item);
	   notify();
   }
   
   public synchronized void consume() throws Exception{
	   System.out.println("Consumer Thread "+Thread.currentThread().getName());
	   while(sharedBuffer.isEmpty()) {
		   System.out.println("buffer is Empty, Waiting for producer");
		   wait();
	   }
	   int val=sharedBuffer.poll();
	   System.out.println("Cosumed Item "+val);
	   notify();
   }
}
