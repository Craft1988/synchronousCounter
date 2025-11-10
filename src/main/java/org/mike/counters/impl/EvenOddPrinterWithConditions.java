package org.mike.counters.impl;

import org.mike.counters.EvenOddCountStrategy;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class EvenOddPrinterWithConditions implements EvenOddCountStrategy {
    private final int max;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition evenCondition = lock.newCondition();
    private final Condition oddCondition = lock.newCondition();
    private boolean evenTurn = false;

    public EvenOddPrinterWithConditions(int max) {
        this.max = max;
    }

    @Override
    public void printOdd() {
        for (int i = 1; i <= max; i += 2) {
            lock.lock();
            try {
                while (evenTurn) oddCondition.await();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName() + " prints: " + i);
            evenTurn = true;
            evenCondition.signal();
            lock.unlock();
        }
    }

    @Override
    public void printEven() {
        for (int i = 2; i <= max; i += 2) {
            lock.lock();
            try {
                while (!evenTurn) evenCondition.await();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName() + " prints: " + i);
            evenTurn = false;
            oddCondition.signal();
            lock.unlock();
        }
    }
}
