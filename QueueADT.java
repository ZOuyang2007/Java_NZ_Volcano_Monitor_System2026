
 /**
  * Defines the operations for a queue that stores double values.
  * A queue follows the FIFO (First In, First Out) principle, meaning
  * the first value added is the first value removed.
  */
public interface QueueADT {

    /**
     * Adds a value to the back of the queue.
     @param value the value to add to the queue
     */
    void enqueue(double value);

    /**
     * Removes and returns the value at the front of the queue.
     @return the value removed from the queue
     */
    double dequeue();

    /**
     * Returns the value at the front of the queue without removing it.
     @return the value at the front of the queue
     */
    double peek();

    /**
     * Checks whether the queue contains no values.
     @return true if the queue is empty; false otherwise
     */
    boolean isEmpty();

    /**
     * Checks whether the queue has reached its maximum capacity.
     @return true if the queue is full; false otherwise
     */
    boolean isFull();

    /**
     * Returns the number of values currently stored in the queue.
     @return the number of values in the queue
     */
    int size();

    /**
     * Returns the values in the queue as an array, ordered from
     * the oldest value to the newest value.
     @return an array containing the queue's values in FIFO order
     */
    double[] toArray();
}