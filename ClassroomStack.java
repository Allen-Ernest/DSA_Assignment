import java.util.Stack;

public class ClassroomStack {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        stack.push("A11");
        stack.push("B12");
        stack.push("W7");
        stack.push("TT3-1");
        stack.push("C2");

        System.out.println("Stack: " + stack);
        stack.pop();
        stack.pop();

        System.out.println("After removing two classrooms: " + stack);
    }
}
