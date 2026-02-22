package main;
public class StackUnderflow extends RuntimeException {
    public StackUnderflow(String message) {
        super(message);
    }
}
// test