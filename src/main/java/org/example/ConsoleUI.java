package org.example;

public class ConsoleUI {
    private final int totalLines;

    public ConsoleUI(int totalLines) {
        this.totalLines = totalLines;
        for (int i = 0; i < totalLines; i++) {
            System.out.println();
        }
    }

    public synchronized void updateProgress(int threadSequentialNum, long threadId, String progressBar, String timeStats) {
        int linesToMoveUp = totalLines - threadSequentialNum;
        String moveUp = "\033[" + linesToMoveUp + "A";
        String moveDown = "\033[" + linesToMoveUp + "B";

        String outputMessage = String.format("Поток #%d (ID: %4d) |%s| %s",
                (threadSequentialNum + 1), threadId, progressBar, timeStats);

        System.out.print(moveUp + "\r" + outputMessage + moveDown + "\r");
    }
}