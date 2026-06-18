package org.example;

import java.util.concurrent.CountDownLatch;

public class Main {
    private static final int THREADS_COUNT = 5;
    private static final int CALC_LENGTH = 40;

    public static void main(String[] args) {
        System.out.println("🚀 Запуск многопоточного расчёта...\n");
        ConsoleUI consoleUI = new ConsoleUI(THREADS_COUNT);
        CountDownLatch latch = new CountDownLatch(THREADS_COUNT);

        for (int i = 0; i < THREADS_COUNT; i++) {
            Worker worker = new Worker(i, CALC_LENGTH, consoleUI, latch);
            Thread thread = new Thread(worker);
            thread.start();
        }

        try {
            latch.await();
            System.out.println("\n✅ Все потоки успешно завершили работу!");
        } catch (InterruptedException e) {
            System.err.println("Главный поток был прерван!");
            Thread.currentThread().interrupt();
        }
    }
}