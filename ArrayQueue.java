import java.util.*;

/**
 An array-based implementation of a queue that stores double values.
 */
public class ArrayQueue implements QueueADT {
    private final double[] items;
    private int front = 0;
    private int size = 0;

    /**
     * Constructs an empty queue with the specified capacity.
     @param capacity the maximum number of items the queue can hold
     @throws IllegalArgumentException if capacity is less than or equal to 0
     */
    public ArrayQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be > 0");
        }
        items = new double[capacity];
    }

    /**
     * Adds an item to the back of the queue.
     @param item the double value to add to the queue
     @throws IllegalStateException if the queue is full
     */
    @Override
    public void enqueue(double item) {
        if (isFull()) {
            throw new IllegalStateException("Queue is full");
        }
        items[size] = item;
        size++;
    }

    /**
     * Removes and returns the oldest item in the queue.
     @return the item removed from the front of the queue
     @throws NoSuchElementException if the queue is empty
     */
    @Override
    public double dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        double item = items[front];
        for (int count = 0; count < size - 1; count++) {
            items[count] = items[count + 1];
        }
        size--;
        return item;
    }

    /**
     * Returns the oldest item without removing it from the queue.
     @return the item at the front of the queue
     @throws NoSuchElementException if the queue is empty
     */
    @Override
    public double peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return items[front];
    }

    /**
     * Checks whether the queue contains no items.
     @return true if the queue is empty; false otherwise
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Checks whether the queue has reached its maximum capacity.
     @return true if the queue is full; false otherwise
     */
    @Override
    public boolean isFull() {
        return size == items.length;
    }

    /**
     * Returns the number of items currently stored in the queue.
     @return the current number of items in the queue
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Returns a copy of the queue's items in FIFO order,
     * from the oldest item to the newest.
     @return an array containing the queue's items
     */
    @Override
    public double[] toArray() {
        double[] copy = new double[size];
        for (int i = 0; i < size; i++) {
            copy[i] = items[i];
        }
        return copy;
    }
}