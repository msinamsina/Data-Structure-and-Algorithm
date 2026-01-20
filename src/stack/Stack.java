package stack;

public class Stack {
    private int size;
    private int top = -1;
    private Object[] stackArray;
    public Stack(int size){
        this.stackArray = new Object[size];
        this.size = size;
    }

    public void push(Object data){
        if (this.top < this.size -1){
            this.stackArray[++this.top] = data;
        }
    }

    public Object pop(){
        if (this.top > -1){
            return this.stackArray[this.top--];
        }
        return null;
    }

    public static void main(String[] args) {
        Stack stack = new Stack(3);
        System.out.println(stack.pop());
        stack.push(1);
        stack.push("Sina");
        stack.push(3);
        stack.push(4);
        stack.push(5);
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
    }
}
