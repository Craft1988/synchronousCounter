package org.mike.counters.impl;

import org.mike.counters.EvenOddCountStrategy;

public class SynchronizedEvenOddPrinter implements EvenOddCountStrategy {
    private final int max;
    private final Object lock = new Object();
    private boolean evenTurn = false;

    public SynchronizedEvenOddPrinter(int max) {
        this.max = max;
    }

    @Override
    public void printOdd() {
        for (int i = 1; i <= max; i += 2) {
            synchronized (lock) {
                while (evenTurn) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println(Thread.currentThread().getName() + " prints: " + i);
                evenTurn = true;
                lock.notifyAll();
            }
        }
    }

    @Override
    public void printEven() {
        for (int i = 2; i <= max; i += 2) {
            synchronized (lock) {
                while (!evenTurn) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println(Thread.currentThread().getName() + " prints: " + i);
                evenTurn = false;
                lock.notifyAll();
            }
        }
    }
}