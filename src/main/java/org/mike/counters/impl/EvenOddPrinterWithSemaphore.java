package org.mike.counters.impl;

import org.mike.counters.EvenOddCountStrategy;

import java.util.concurrent.Semaphore;

public class EvenOddPrinterWithSemaphore implements EvenOddCountStrategy {
    private final int max;
    private final Semaphore oddSem = new Semaphore(1);
    private final Semaphore evenSem = new Semaphore(0);

    public EvenOddPrinterWithSemaphore(int max) {
        this.max = max;
    }


    @Override
    public void printOdd() {
        for (int i = 1; i <= max; i += 2) {
            try {
                oddSem.acquire();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName() + " prints: " + i);
            evenSem.release();
        }
    }

    @Override
    public void printEven() {
        for (int i = 2; i <= max; i += 2) {
            try {
                evenSem.acquire();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName() + " prints: " + i);
            oddSem.release();
        }
    }
}
