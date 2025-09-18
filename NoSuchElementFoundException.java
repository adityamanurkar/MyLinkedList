/**
 * Exception thrown when an operation is performed on an empty collection
 * and no element is available.
 */
public class NoSuchElementFoundException extends RuntimeException {
    /**
     * Constructs a new NoSuchElementFoundException with the specified detail message.
     *
     * @param desc the detail message
     * @author Aditya Manurkar
     */
    NoSuchElementFoundException(String desc) {
        super(desc);
    }
}