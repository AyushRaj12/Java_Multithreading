package Multithreading;

public class MonitorLock {
    public synchronized void task1() {
    	try {
    		System.out.println("Inside task 1 synchronised");
    	}catch (Exception e) {
			// TODO: handle exception
		}
    }
    
    public void task2() {
    	try {
    		System.out.println("Inside task 2");
    		synchronized (this) {
    			System.out.println("Inside task 2 synchronised");
			}
    	}catch (Exception e) {
			// TODO: handle exception
		}
    }
    
    public void task3() {
    	try {
    		System.out.println("Inside task 3");
    	}catch (Exception e) {
			// TODO: handle exception
		}
    }
    
}
