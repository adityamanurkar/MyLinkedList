/**
 * Exception thrown to indicate that an index is out of bounds
 * for the current list size.
 */
public class MyIndexOutOfBoundException extends RuntimeException {
    /**
     * Constructs a new MyIndexOutOfBoundException with the specified detail message.
     *
     * @param desc the detail message
     * @author Aditya Manurkar
     */
    MyIndexOutOfBoundException(String desc) {
        super(desc);
    }
}