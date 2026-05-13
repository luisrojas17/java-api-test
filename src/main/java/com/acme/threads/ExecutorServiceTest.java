package com.acme.threads;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/**
 * This class shows how to use the ExecutorService to execute tasks through a thread pool.
 *
 * @author josel.rojas
 * 
 * @see com.acme.threads.TaskExecutorServiceTest
 *	
 */
public class ExecutorServiceTest {

	/**
	 * This is a ExecutorService through which it is created a thread pool.
	 */
	private final ExecutorService executorService;
	
	public ExecutorServiceTest(ExecutorService executorService) {
		this.executorService = executorService;
	}
	
	public List<Task> process(List<Task> tasks) {
		
		if(null == tasks || tasks.isEmpty()) {
			throw new IllegalArgumentException("You must provide a list with at least one task to execute.");
		}
		
		System.out.println("Starting to process " + tasks.size() + " tasks.");
				
		List<Task> tResults = null;
		
		try {
			
			CallableService cs = null;
			List<CallableService> tasksToExecute = new ArrayList<>();
			
			for(Task t: tasks) {
				
				cs = new CallableService(t);
				
				tasksToExecute.add(cs);
			}
			
			List<Future<Task>> processedTasks = executorService.invokeAll(tasksToExecute);			
			
			if(processedTasks != null) {
			
				tResults = new ArrayList<>(processedTasks.size());
				
				for(Future<Task> f: processedTasks) {
			
					if(!f.isCancelled()) {
						tResults.add(f.get());
					}
				}
			
				System.out.println("\tIt was processed " + processedTasks.size() + " task.");
				
			}	
						
			System.out.println("Ending to process " + tasks.size() + " tasks.");
			
		} catch (InterruptedException | ExecutionException e) {
			
			e.printStackTrace();
			
		} finally {
			
			if(null != executorService) {
			
				executorService.shutdown();
				
			}
			
		}
		
		return tResults;
	}
	
}
