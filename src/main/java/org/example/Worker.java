package org.example;

import java.util.concurrent.CountDownLatch;

public class Worker implements Runnable {
    private final int sequentialNum;
    private final int calcLength;
    private final ConsoleUI consoleUI;
    private final CountDownLatch latch;

    public Worker(int sequentialNum, int calcLength, ConsoleUI consoleUI, CountDownLatch latch) {
        this.sequentialNum = sequentialNum;
        this.calcLength = calcLength;
        this.consoleUI = consoleUI;
        this.latch = latch;
    }

    @Override
    public void run() {
        long threadId = Thread.currentThread().threadId();
        long startTime = System.currentTimeMillis();
        StringBuilder progressBar = new StringBuilder();

        for (int i = 0; i < calcLength; i++) {
            progressBar.append(" ");
        }

        for (int i = 0; i < calcLength; i++) {
            try {
                int sleepTime = 50 + (int)(Math.random() * 100);
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            progressBar.setCharAt(i, '█');
            consoleUI.updateProgress(sequentialNum, threadId, progressBar.toString(), "В процессе...");
        }

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        consoleUI.updateProgress(sequentialNum, threadId, progressBar.toString(), "Готово! Время: " + duration + " мс.");
        latch.countDown();
    }
}