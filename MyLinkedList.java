import java.util.*;

/**
 * 
 * 
 * A simple singly linked list implementation supporting
 * add, remove, get, and set operations.
 * >
 * <br>
 * 
 * 1.<b>Linkedlist </b> is an implementation class foe list interface.
 * 
 * 2.It was introduced in JDK 1.2 &amp; defined in java.util package.
 * 
 * 3.Linkedlist preserves the insertion order of elements (Node)
 * 
 * 4.It allows us to store duplicate "elements. as well as 1" values-multiple, null values.
 * 
 * 5.Linked List implementation is not synchronized and because of which its not "thread safe".
 * 
 * 6.The interanal implementation of j'aven linked list is dubly linked List" (DataStructure)
 * 
 * 7.Linkedlist stores the element (node) at non-contiguous location &amp; is suitable for insertion or
 *  removing of elements because it doesn't performs shifiting operation
 * 
 * TimeComplaxity For LnkedList(doubly)
 * operations                       TimeComplaxity
 * search                               O(n)
 * Insert at head                       O(1)    
 * Insert at tail                       O(1)
 * Delete at head                       O(1)
 * Delete at tail                       O(1)
 * Access by index                      O(n)
 * 
 * 
 * 8.LinkedList has dynamic Size (No fixed length like arrays)
 * 
 * 9.Its slower in accessing the elements. (Must traverse Nodes one by one)
 * 
 * 10.Linked List is used for implementing stacks, Ques, graphs, Frees- HashMaps, etc.
 * 
 * 11.Linked List implements to interfaces.
 * 1) List
 * 2) Therefore    
 * 
 * 12.Other interfaces implemented by Linkedlist
 * 1) Iterable 
 * 2)Collection
 * 3)serializable
 * 4)clonable
 * 5)Queue     
 * 
 * Linked list can be implemented in 3 ways:-
 * 1) Singly Linked List
 * 2) Doubly LinkedList
 * 3)Circular LinkedList
 * 
 *
 * @param <E> the type of elements maintained by this list
 * 
 * @author Aditya Manurkar
 * @version 1.1
 * 
 * ============================================================================
 *                                End of MyLinkedList Class
 * ============================================================================
 */
@SuppressWarnings("unchecked")
public class MyLinkedList<E> {

    /**
 * Constructs an empty MyLinkedList.
 */
    public MyLinkedList() {
    // default constructor body can be empty
    }

    /** 
     * It constructs new Linkedlist inked list containing all the
     *  elements of the given collectin in the same order return by collection iterator.
     * 
     * If the specified collection is null.
     * 
     * 
     * It throws "NullPointerException".
     * 
     * 
     * It creates a shallow copy of the specified collection.
     *
     * @param c the collection whose elements are to be placed into this list
     * @throws NullPointerException if the specified collection is null
     */
    public MyLinkedList(Collection<? extends E> c) {
        this(); // Call the default constructor to initialize
        if (c == null) {
            throw new NullPointerException("The specified collection is null");
        }
        for (E element : c) {
            add(element);
        }
    }

    private Node<E> head;
    private Node<E> tail;
    private int index;

    /**
     * Inner class representing a node in the linked list.
     *
     * @param <E> the type of element stored in the node
     */
    private class Node<E> {
        E ele;
        Node<E> next;

        /**
         * Constructs a Node with the given element.
         *
         * @param ele the element to store in the node
         */
        public Node(E ele) {
            this.ele = ele;
        }
    }

    /**
     * Returns a string representation of the list.
     *
     * @return the string representation of the list
     */
    @Override
    public String toString() {
        String op = "[";
        if (index == 0) {
            return "[]";
        } else {
            Node<E> currNode = head;
            while (currNode.next != null) {
                op += currNode.ele + ", ";
                currNode = currNode.next;
            }
            op += currNode.ele + "]";
        }
        return op;
    }

    /**
     * Adds an element at the end of the list.
     *
     * @param ele the element to add
     */
    public void add(E ele) {
        Node<E> newNode = new Node<>(ele);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        index++;
    }

    /**
     * Returns the number of elements in the list.
     *
     * @return the size of the list
     */
    public int size() {
        return index;
    }

    /**
     * Returns the first element of the list.
     *
     * @return the first element
     * @throws NoSuchElementFoundException if the list is empty
     */
    public E getFirst() {
        if (index == 0) throw new NoSuchElementFoundException("List is empty");
        return head.ele;
    }

    /**
     * Returns the last element of the list.
     *
     * @return the last element
     * @throws NoSuchElementFoundException if the list is empty
     */
    public E getLast() {
        if (index == 0) throw new NoSuchElementFoundException("List is empty");
        return tail.ele;
    }

    /**
     * Removes and returns the first element of the list.
     *
     * @return the removed element
     * @throws NoSuchElementFoundException if the list is empty
     */
    public E removeFirst() {
        if (index == 0) throw new NoSuchElementFoundException("List is empty");
        E temp = head.ele;
        head = head.next;
        if (index == 1) tail = null;
        index--;
        return temp;
    }

    /**
     * Removes and returns the last element of the list.
     *
     * @return the removed element
     * @throws NoSuchElementFoundException if the list is empty
     */
    public E removeLast() {
        if (index == 0) throw new NoSuchElementFoundException("List is empty");
        if (index == 1) {
            E temp = head.ele;
            head = tail = null;
            index--;
            return temp;
        }
        Node<E> currNode = head;
        while (currNode.next != tail) {
            currNode = currNode.next;
        }
        E temp = tail.ele;
        currNode.next = null;
        tail = currNode;
        index--;
        return temp;
    }

    /**
     * Adds an element at the beginning of the list.
     *
     * @param ele the element to add
     */
    public void addFirst(E ele) {
        Node<E> newNode = new Node(ele);
        newNode.next = head;
        head = newNode;
        if (index == 0) tail = newNode;
        index++;
    }

    /**
     * Adds an element at the end of the list.
     *
     * @param ele the element to add
     */
    public void addLast(E ele) {
        add(ele);
    }

    /**
     * Returns the element at the given index.
     *
     * @param index the index of the element to return
     * @return the element at the specified index
     * @throws MyIndexOutOfBoundException if the index is invalid
     */
    public E get(int index) {
        if (index < 0 || index >= size())
            throw new MyIndexOutOfBoundException("index: " + index + ", Size: " + size());
        Node<E> currNode = head;
        for (int i = 0; i < index; i++) {
            currNode = currNode.next;
        }
        return currNode.ele;
    }

    /**
     * Replaces the element at the specified position with a new value.
     *
     * @param index the index of the element to replace
     * @param ele   the new element
     * @return the old element
     * @throws MyIndexOutOfBoundException if the index is invalid
     */
    public E set(int index, E ele) {
        if (index < 0 || index >= size())
            throw new MyIndexOutOfBoundException("index: " + index + ", Size: " + size());
        Node<E> currNode = head;
        for (int i = 0; i < index; i++) {
            currNode = currNode.next;
        }
        E temp = currNode.ele;
        currNode.ele = ele;
        return temp;
    }

    /**
     * Inserts an element at a specified position in the list.
     *
     * @param index the index at which the element should be inserted
     * @param ele   the element to insert
     * @throws MyIndexOutOfBoundException if the index is invalid
     */
    public void add(int index, E ele) {
        if (index < 0 || index > size())
            throw new MyIndexOutOfBoundException("index: " + index + ", Size: " + size());
        if (index == 0) {
            addFirst(ele);
            return;
        } else if (index == size()) {
            addLast(ele);
            return;
        }
        Node<E> currNode = head;
        for (int i = 0; i < index - 1; i++) {
            currNode = currNode.next;
        }
        Node<E> newNode = new Node<>(ele);
        newNode.next = currNode.next;
        currNode.next = newNode;
        this.index++;
    }

    /**
     * Removes the element at the specified index and returns it.
     *
     * @param index the index of the element to remove
     * @return the removed element
     * @throws MyIndexOutOfBoundException if the index is invalid
     */
    public E remove(int index) {
        if (index < 0 || index >= size())
            throw new MyIndexOutOfBoundException("index: " + index + ", Size: " + size());
        if (index == 0) {
            return removeFirst();
        }
        Node<E> currNode = head;
        for (int i = 0; i < index - 1; i++) {
            currNode = currNode.next;
        }
        Node<E> toDelete = currNode.next;
        E temp = toDelete.ele;
        currNode.next = toDelete.next;
        if (toDelete == tail) {
            tail = currNode;
        }
        this.index--;
        return temp;
    }
}

