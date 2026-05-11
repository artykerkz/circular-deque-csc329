package edu.farmingdale.gerstl.circulardeque;
/**
 * Gerstl Test Infrastructure. (c) 2025, v1.4 David Gerstl, all rights reserved
 * for use in my CSC programming classes Displays all classes that implement the
 * RunTest interface and allows the user to run them. Displays the results of
 * the run Also shows the hash of every java class with the word Test in the
 * name (for a future version, swap that to using ClassGraph too to find classes
 * implementing RunTest) V1.4 IntelliJ Migration
 */
import java.util.Iterator;
/**
 * Class implementing a contiguous memory circular deque. note that this
 * automatically grows, and is design to be O(1)* for inserts.
 *
 * @author gerstl
 */
public class CircularStringDeque implements Iterable<String> {
    String data[];
    int capacity;
    int currentSize;
    int firstIndex;
    int lastIndex;

    /**
     * Allocates the initial contiguous memory block of size "size" Note that
     * there is no default ctor for this class
     *
     * @param size int with the initial size of the memory.
     */
    public CircularStringDeque(int size) {
        // FILL IN
        capacity = size;
        data = new String[capacity];
        currentSize = 0;
        firstIndex = 0;
        lastIndex = 0;
    }

    int rolloverIndexForward(int index) {
        return (index + 1) % capacity;
    }

    int rolloverIndexBackward(int index) {
        return (index > 0) ? index - 1 : capacity - 1;
    }

    /**
     * Internal method to track whether buffer is full.
     *
     * @return a Boolean indicating whether the current buffer is full
     */
    Boolean full() {
        // FILL IN
        return currentSize == capacity;
    }
    private void resize() {
        int newCapacity = capacity * 2;
        String[] newData = new String[newCapacity];

        int index = firstIndex;

        for (int i = 0; i < currentSize; i++) {
            newData[i] = data[index];
            index = rolloverIndexForward(index);
        }
        data = newData;
        capacity = newCapacity;
        firstIndex = 0;
        lastIndex = currentSize - 1;
    }

    /**
     * Adds the parameter String to the beginning of the deque.
     *
     * @param addMe String to add
     */
    public void addFirst(String addMe) {
        // FILL IN
        if (full()) {
            resize();
        }
        if (isEmpty()) {
            data[firstIndex] = addMe;
        } else {
            firstIndex = rolloverIndexBackward(firstIndex);
            data[firstIndex] = addMe;

        }
        currentSize += 1;
    }

    /**
     * Adds the parameter String to the end of the deque.
     *
     * @param addMe String to add
     */
    public void addLast(String addMe) {
        // FILL IN
        if (full()) {
            resize();
        }
        if (isEmpty()) {
            data[lastIndex] = addMe;
        } else {
            lastIndex = rolloverIndexForward(lastIndex);
            data[lastIndex] = addMe;
        }
        currentSize += 1;

    }

    /**
     * Remove the first item in the deque. Undefined if the deque is empty
     *
     * @return A string, the former first item in the deque.
     */
    public String removeFirst() {
        // FILL IN
        String removed = data[firstIndex];
        firstIndex = rolloverIndexForward(firstIndex);
        currentSize -= 1;

        if (currentSize == 0) {
            firstIndex = 0;
            lastIndex = 0;
        }
        return removed;
    }

    /**
     * Remove the last item in the deque. Undefined if the deque is empty
     *
     * @return A String, the former last item in the deque
     */
    public String removeLast() {
        // FILL IN
        String removed = data[lastIndex];
        lastIndex = rolloverIndexBackward(lastIndex);
        currentSize -= 1;

        if (currentSize == 0) {
            firstIndex = 0;
            lastIndex = 0;
        }
        return removed;
    }

    /**
     * Undefined if the deque is empty
     *
     * @return A string, the first item in the deque
     */
    public String getFirst() {
        // FILL IN
        return data[firstIndex];

    }

    /**
     * Undefined if the deque is empty
     *
     * @return A string, the last item in the deque
     */
    public String getLast() {
        // FILL IN
        return data[lastIndex];
    }

    /**
     * Checks if the deque is empty. Must be used as a guard before any of the
     * first/last methods
     *
     * @return a Boolean, if the deque is empty
     */
    public Boolean isEmpty() {
        // FILL IN
        return currentSize == 0;
    }

    /**
     * returns an Iterator<String> for the deque. Note that remove() will throw
     * an exception
     *
     * @return an Iterator defining hasNext() and next()
     */
    public Iterator<String> iterator() {
        var iterRv = new Iterator<String>() {
            int currentPosition = firstIndex;
            int remaining = currentSize;

            @Override
            public boolean hasNext() {
                // System.err.println("hasNext remaining is " + remaining);
                return remaining > 0;
            } // hasNext()

            @Override
            public String next() {
                String rv = data[currentPosition];
                // System.err.print("About to return " + rv +" with index "+ currentPosition);
                currentPosition = rolloverIndexForward(currentPosition);
                --remaining;
                // System.err.println(" currentPosition is now " + currentPosition + "  and remaining is " + remaining);
                return rv;

            } // next()

            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            } // remove()
        }; // anon inner class iterator
        return iterRv;
    }

    /**
     * Convert the deque to String (used in println)
     *
     * @return a string representation of the deque, staring at the front, empty
     * string for empty deque
     */
    public String toString() {
        var rv = new StringBuffer();
        Iterator myIter = iterator();
        while (myIter.hasNext()) {
            rv.append(" " + myIter.next());
        }
        return rv.toString();
    }
}
