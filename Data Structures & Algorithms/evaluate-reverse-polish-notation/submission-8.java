
class Solution {
    public int evalRPN(String[] tokens) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        for (String s : tokens) {
            switch (s) {
                case "+":
                    int op2 = stack.pop();
                    int op1 = stack.pop();
                    stack.push(op1 + op2);
                    break;

                case "-":
                    op2 = stack.pop();
                    op1 = stack.pop();
                    stack.push(op1 - op2);
                    break;

                case "*":
                    op2 = stack.pop();
                    op1 = stack.pop();
                    stack.push(op1 * op2);
                    break;

                case "/":
                    op2 = stack.pop();
                    op1 = stack.pop();
                    stack.push(op1 / op2);
                    break;

                default:
                    stack.push(Integer.parseInt(s));
            }
        }

        return stack.pop();
    }
}
