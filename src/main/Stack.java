package main;
import java.util.Arrays;

public class Stack {
    private int[] A;
    private int n;
    private int top = -1;

    public Stack(int n, int[] A) {
        this.n = n;
        this.A = Arrays.copyOf(A, n);
    }
    public Stack(int n) {
        this.n = n;
        this.A = new int[n];
    }

    @Override
    public String toString() {return "" + Arrays.toString(A);}

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Stack other = (Stack) obj;

        return Arrays.equals(this.A, other.A);
    }

    public void push(int x) {
        if (top == n - 1) {
            resize(n*2);
        }
        top++;
        A[top] = x;
    }

    public int pop() throws StackUnderflow {
        if (empty()) {throw new StackUnderflow("Popping an empty stack!");}
        else {
            int x = A[top];
            top--;
            if (top > 0 && top == n / 4) {
                resize(n / 2);
            }
            return x;
        }
    }

    public void resize(int N) {
        A = Arrays.copyOf(A, N);
        n = A.length;
        }

    public boolean empty(){
        if (top <= 0) {return true;}
        return false;
    }

    public int peek(){return A[top];}

    public int[] getA(){return A;}

    public int size(){return n;}
    }


// test