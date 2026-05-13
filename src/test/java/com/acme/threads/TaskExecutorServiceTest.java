package com.acme.threads;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ForkJoinPool;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * 
 * https://dzone.com/articles/be-aware-of-forkjoinpoolcommonpool
 * https://dzone.com/articles/how-much-memory-does-a-java-thread-take
 * https://www.baeldung.com/java-fork-join
 * 
 * @author josel.rojas
 *
 */
@Slf4j
public class TaskExecutorServiceTest {
	
	private int LENGTH_NUM_CLIENT = 6;
	
	// Given in milliseconds
	private int waitTime = 1000;
	
	// Given in milliseconds
	private int serviceTime = 50;
	
	private ExecutorServiceTest taskExecutorService;
	
	private List<Task> tasks;
	
	@BeforeEach
	void init() {
		
		// Option 1 to create a thread pool
		// Get the total cores or available processors. 
		//int availableCores = Runtime.getRuntime().availableProcessors();
		
		//System.out.println("Processors availables: " + availableCores);
		
		// To calculate the total of threads available in thread pool.
		// This computation depends on total of task to execute and the maximum time to wait to complete task.
		// On the other hand, also you must consider the total time of response for the service. 
		//int threadsInPoolAvailable = availableCores * (waitTime / serviceTime);
		//int threadsInPoolAvailable = availableCores / 2;
		
		//System.out.println("Threads available in thread pool: " + threadsInPoolAvailable);
		
		// Executors.newWorkStealingPool) -> 
		// Creates a ForkJoinPool with parallelism equal to Runtime.availableProcessors(),
		// Or you can customize the parallelism level. 
		//taskExecutorService = 
		//		new TaskExecutorService(Executors.newWorkStealingPool(threadsInPoolAvailable));
		//taskExecutorService = 
		//		new TaskExecutorService(Executors.newWorkStealingPool());
		
		// Option 2 to create a thread pool
		ForkJoinPool fjp = new ForkJoinPool();
		int availableCores = fjp.getParallelism();
		int threadsInPoolAvailable = fjp.getPoolSize();
		
		System.out.println("Processors availables: " + availableCores);
		System.out.println("Threads available in thread pool: " + threadsInPoolAvailable);
		
		taskExecutorService = new ExecutorServiceTest(fjp);
		
		tasks = new ArrayList<>();
		Task t = null;
		
		for(int i = 1; i<=500; ++i) {
			t = new Task(); 
			t.setId(i);
			t.setName(String.format("Task_%d", i));
			t.setNumClient(leftPad(String.format("%d", i)));
			
			tasks.add(t);
		}
	}
	
	@Test
	void process() {
		
		printDetail(taskExecutorService.process(tasks));
		
	}
	
	private String leftPad(String cadena) {
		
		StringBuilder sb = new StringBuilder(cadena);	
		
		while (sb.length() < LENGTH_NUM_CLIENT) {
					
			sb.insert(0, "0");
			
		}
		
		return sb.toString();
	}
	
	/**
	 * This method print the detail of all tasks were processed. This activity is made through 
	 * {@link ForkJoinPool#commonPool()}. The common pool is used by any ForkJoinTask that is not explicitly 
	 * submitted to a specified pool. Using the common pool normally reduces resource usage.
	 * 
	 * * There are three modes you can achieve in commonPool:
	 * 	- parallelism > 2 — JDK creates the (# of CPUs - 1) threads for the commonPool
	 * 	- parallelism = 1 — JDK creates a new thread for every submitted task
	 * 	- parallelism = 0 — a submitted task is executed on a caller thread
	 * 
	 * If you want to override an ergonomic behavior of JDK, you can else specify three system properties:
	 * 	- java.util.concurrent.ForkJoinPool.common.parallelism
	 * 	- java.util.concurrent.ForkJoinPool.common.threadFactory
	 * 	- java.util.concurrent.ForkJoinPool.common.exceptionHandler
	 * 
	 * Consider the next points before uses a common pool. In general there are two kinds of task:
	 * 	- Computational: When you create a task that absolutely avoids any blocking such as I/O operation 
	 * 	  (database invocation, synchronization, thread sleep, etc...). The trick is that it does not matter 
	 * 	  on which thread your task is running, you keep your CPU busy and don't wait for any resources. 
	 * 	  Then, feel free to use commonPool to execute your work.
	 * 	  However, if you intend to use commonPool for blocking tasks, then you need to consider some consequences. 
	 * 	  If you have more than three available CPUs, then your commonPool is automatically sized to two threads 
	 * 	  and you can very easily block execution of any other part of your system that uses the commonPool at 
	 * 	  the same time by keeping the threads in a blocked state.
	 * 
	 * 	- Blocking: When you create task that depends on resources and I/O operations (database invocation, 
	 * 	  synchronization, thread sleep, etc.). For example, downloads tens of files using HTTP. In this scenaries
	 * 	  you must build a custom thread pool.
	 * 
	 * So, the reason why you should not use blocking calls (in this way), is that the common pool parallelism 
	 * has been configured to utilize the existing CPU cores, assuming non-blocking jobs. Blocked threads will reduce 
	 * the parallelism for other task using the same pool.
	 *  
	 * @param tasks
	 */
	public void printDetail(final List<Task> tasks) {
		
		System.out.println("Staring check tasks processed...");
		
		if(null != tasks) {
			
			// This operation uses ForkJoinPool.commonPool
			System.out.println("\tCommonPool Parallelism: " + ForkJoinPool.commonPool().getParallelism());
	        System.out.println("\tCommonPool Common Parallelism: " + ForkJoinPool.getCommonPoolParallelism());
	        System.out.println("");
	        
			tasks.parallelStream().forEach(t -> {
					System.out.println("\t" + Thread.currentThread().getName() + ": " + t);
		
				}
			);
		}
		
		System.out.println("Ending check tasks processed.");
	}
}
