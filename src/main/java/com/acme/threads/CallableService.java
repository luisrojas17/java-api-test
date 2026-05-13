package com.acme.threads;

import java.util.concurrent.Callable;

/**
 * This is the class that perform the work to do it.
 * Use the Callable interface to define the task to be executed and return a result.
 *  
 * @author josel.rojas
 *
 */
public class CallableService implements Callable<Task> {

	private final Task task;
	
	public CallableService(Task task) {
		this.task = task;
	}
	
	@Override
	public Task call() throws Exception {
		
		task.setState("Processed");
		task.setProcessedBy(Thread.currentThread().getName());
		
		CallableService.blockingOperation();
		
		return task;
	}
	
	private static void blockingOperation() throws InterruptedException {
        
		Thread.currentThread().sleep(1000);
		//This block the main thread.
        //Thread.sleep(1000);
        
    }

}
