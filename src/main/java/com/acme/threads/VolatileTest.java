package com.acme.threads;

/**
 * This class shows the use of the keyword volatile.
 *
 * @author josel.rojas
 *
 */
public class VolatileTest {

    /**
     * To allows the visibility of the variable counter between threads. That is to say
     * One thread can write and another thread can read.
     */
    private static volatile int counter = 0;
    //private static int counter = 0;

    public static void main(String[] args) {

        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {

                int local_counter = counter;

                while(local_counter <= 10){
                    if (counter != local_counter) {
                        System.out.println("[T1] Local counter has changed");
                        local_counter = counter;
                    }
                }
            }
        });

        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {

                int local_counter = counter;
                while(local_counter <= 10){
                    System.out.println("[T2] Incremented counter to: " + (local_counter + 1));
                    counter = ++local_counter;

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });

        t1.start();
        t2.start();

    }
}
