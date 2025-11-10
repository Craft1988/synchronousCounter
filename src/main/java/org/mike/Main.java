package org.mike;

import org.mike.counters.EvenOddCountStrategy;
import org.mike.counters.impl.EvenOddPrinterWithConditions;
import org.mike.counters.impl.EvenOddPrinterWithSemaphore;
import org.mike.counters.impl.SynchronizedEvenOddPrinter;

public class Main {
    static final int magicNumber = 8;
    public static void main(String[] args) {
        print(new SynchronizedEvenOddPrinter(magicNumber));
        System.out.println();
        print(new EvenOddPrinterWithConditions(magicNumber));
        System.out.println();
        print(new EvenOddPrinterWithSemaphore(magicNumber));
    }

    static void print(EvenOddCountStrategy countStrategy) {
        Thread even = new Thread(countStrategy::printEven);
        Thread odd = new Thread(countStrategy::printOdd);

        even.start();
        odd.start();

        try {
            even.join();
            odd.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}