package ArratStackString;

public class Tester {
    public static void main(String[] args) {
        ArrayStackString stack1 = new ArrayStackString(3);
        stack1.push("Orange");
        stack1.push("tomato");
        stack1.push("Lemon");
        stack1.push("Mango");



        stack1.display();

        System.out.println("-----------------------");

        String out = stack1.pop();
        System.out.println("Removed element: " + out);
        System.out.println("The last element: " + stack1.peek());
        System.out.println("The size of the stack: " + stack1.size());
        System.out.println("Is the stack empty? " + stack1.isempty());

    }
}
