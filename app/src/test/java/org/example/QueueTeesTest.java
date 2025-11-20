package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QueueTeesTest {

    @Test
    public void testEnqueueAndSize() {
        QueueTees queue = new QueueTees();
        assertEquals(0, queue.size());

        queue.enqueue(new Puppy());
        assertEquals(1, queue.size());
    }

    @Test
    public void testDequeue() {
        QueueTees queue = new QueueTees();
        Cutie c = new Kitty();
        queue.enqueue(c);

        Cutie removed = queue.dequeue();
        assertEquals(c.description(), removed.description());
        assertEquals(0, queue.size());
    }

    @Test
    public void testDequeueEmpty() {
        QueueTees queue = new QueueTees();
        assertNull(queue.dequeue());
    }

    @Test
    public void testQueueOrder() {
        QueueTees queue = new QueueTees();

        Puppy p = new Puppy();
        Kitty k = new Kitty();
        PygmyMarmoset m = new PygmyMarmoset();

        queue.enqueue(p);
        queue.enqueue(k);
        queue.enqueue(m);

        assertEquals(p.description(), queue.dequeue().description());
        assertEquals(k.description(), queue.dequeue().description());
        assertEquals(m.description(), queue.dequeue().description());
    }
}