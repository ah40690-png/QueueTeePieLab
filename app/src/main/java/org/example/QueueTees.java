package org.example;

public class QueueTees {

    private Cutie[] queue;
    private int front;
    private int back;
    private int count;

    public QueueTees() {
        queue = new Cutie[10];
        front = 0;
        back = 0;
        count = 0;
    }

    public void enqueue(Cutie c) {
        if (count == queue.length) {
            System.out.println("Queue is full. Cannot enqueue.");
            return;
        }
        queue[back] = c;
        back = (back + 1) % queue.length;
        count++;
    }

    public Cutie dequeue() {
        if (count == 0) {
            System.out.println("Queue is empty. Cannot dequeue.");
            return null;
        }
        Cutie removed = queue[front];
        front = (front + 1) % queue.length;
        count--;
        return removed;
    }

    public int size() {
        return count;
    }
}