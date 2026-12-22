
/** Stack ADT (LIFO) 
*/
public interface StackADT {
    /** Adds an item to the top
    */
    void push(Alert alert);
    /** Removes and returns the top item. Throws NoSuchElementException if empty
    */
    Alert pop();
    /** Returns the top item without removing it. Throws NoSuchElementException if empty
    */
    Alert peek();
    /** Returns whether the stack is empty or not 
    */
    boolean isEmpty();
    /** Returns the size of the stack
    */
    int size();
    /** Returns Alerts in array 
    */
    Alert[] toArray();
}
 