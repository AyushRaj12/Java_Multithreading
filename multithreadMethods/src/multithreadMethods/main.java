package multithreadMethods;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          SharedResources sharedResources=new SharedResources(3);
          
          Thread producerThread=new Thread(()->{
        	  try {
        	  for(int i=0;i<6;i++) {
        		  sharedResources.produce(i);
        	  }}catch (Exception e) {
				// TODO: handle exception
			}
          });
          
          Thread consumerThread=new Thread(()->{
        	  try {
            	  for(int i=0;i<6;i++) {
            		  sharedResources.consume();
            	  }}catch (Exception e) {
    				// TODO: handle exception
    			}
          });
          
          producerThread.start();
          consumerThread.start();
          
          
          incrementProblem incrementProblem=new incrementProblem();
         /* for(int i=0;i<400;i++) {
        	  incrementProblem.increment();
          }*/
          
          Thread t1=new Thread(()->{
        	  for(int i=0;i<20000;i++) {
        		  incrementProblem.increment();
        	  }
          });
          
          Thread t2=new Thread(()->{
        	  for(int i=0;i<200000;i++) {
        		  incrementProblem.increment();
        	  }
          });
          
          Thread t3=new Thread(()->{
        	  for(int i=0;i<200000;i++) {
        		  incrementProblem.increment();
        	  }
          });
          
          Thread t4=new Thread(()->{
        	  for(int i=0;i<200000;i++) {
        		  incrementProblem.increment();
        	  }
          });
          
          Thread t5=new Thread(()->{
        	  for(int i=0;i<200000;i++) {
        		  incrementProblem.increment();
        	  }
          });
          
          Thread t6=new Thread(()->{
        	  for(int i=0;i<200000;i++) {
        		  incrementProblem.increment();
        	  }
          });
          t1.start();
          t2.start();
          t3.start();
          t4.start();
          t5.start();
          t6.start();
          
          
          try {
        	  t1.join();
        	  t2.join();
        	  t3.join();
        	  t4.join();
        	  t5.join();
        	  t6.join();
        	  
          }catch (Exception e) {
			// TODO: handle exception
		}
          
          System.out.print(incrementProblem.get());
	}

}
