//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package main;
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Stack stack = new Stack(5);

        for (int i = 1; i < 6; i++) {
            stack.push(i);
        }
        stack.push(6);
        System.out.println(stack);
        // test
    }
}