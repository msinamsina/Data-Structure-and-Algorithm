package stack;

import java.util.Stack;

public class PostfixCalculator {
    public static int calc(String expression){
        Stack<Integer> stack = new Stack<Integer>();

        System.out.println();

        for (char c: expression.toCharArray())
        {
            if ( Character.isDigit(c)){
                stack.push((int)c - '0');
            }
            else {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                System.out.printf("%d %s %d\n", operand1, c, operand2);
                switch (c){
                    case '+':
                        stack.push(operand1 + operand2);
                        break;
                    case '-':
                        stack.push(operand1 - operand2);
                        break;
                    case '/':
                        stack.push(operand1 / operand2);
                        break;
                    case '*':
                        stack.push(operand1 * operand1);
                        break;
                }
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        System.out.println(calc("23+5*"));
    }
}
