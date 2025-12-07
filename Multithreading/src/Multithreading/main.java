package Multithreading;
public class main {
     public static void main(String args[]) {
    	
    	 // using runnable interface
    	/* MultithreadingRunnableInterface runnableObj=new MultithreadingRunnableInterface();
    	 Thread thread= new Thread(runnableObj);
    	 thread.start();
    	 System.out.println(thread.currentThread().getName());*/
    	 //thread.run();
    	 
    	 /*MultithreadingextendThread thread2=new MultithreadingextendThread();
    	 thread2.start();*/
    	 
    	 //Monitor lock example(it applies on object)
    	 
    	 MonitorLock obj=new MonitorLock();
    	 Thread t1=new Thread(()->{obj.task1();}) ;
    	 Thread t2=new Thread(()->{obj.task2();}) ;
    	 Thread t3=new Thread(()->{obj.task3();}) ;
    	 t1.start();
    	 t2.start();
    	 t3.start();
     }
}
