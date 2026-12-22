import java.util.*;
/** Unbounded stack built from a singly linked list of nodes 
*/
public class LinkedStack implements StackADT {
    private static class Node {
        final Alert alert;
        final Node next;

        Node(Alert alert, Node next) {
            this.alert = alert;
            this.next = next;
        }
    }
 
    private Node top = null;
    private int size = 0;
 
    @Override
    /** Method to add item to top of stack
     */
    public void push(Alert alert) {
        top = new Node(alert, top);   
        size++;
    }
 
    @Override
    /** Method to return and remove the top item of stack 
    @return alert the top of stack 
     */
    public Alert pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        Alert alert = top.alert;
        top = top.next;
        size--;
        return alert;
    }
 
    @Override
    /** Method to return the top item of stack without removing
        @return the top of stack 
     */
    public Alert peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return top.alert;
    }
 
    @Override
    /** Method that returns wthether stack is empty or not
    @return boolean 
     */
    public boolean isEmpty() { 
        return top == null; 
    }
 
    @Override
    /** Method that returns the size of the stack
    @return size Size of the stack
     */
    public int size() { 
        return size; 
    }
 
    @Override
    /** Method that returns a copy stack in a array form 
    @return copy Copy of stack in array form
    */
    public Alert[] toArray() {
        Alert[] copy = new Alert[size];
        Node current = top;
        for (int i = 0; i < size; i++) {
            copy[i] = current.alert;
            current = current.next;
        }
        return copy;
    }
}