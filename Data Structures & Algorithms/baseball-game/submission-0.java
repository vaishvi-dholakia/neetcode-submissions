class Solution {
    int top = -1;
    int[] stack;

    void push(int x) {
        if (top < stack.length - 1) {
            stack[++top] = x;
        }
    }

    int pop() {
        if (top != -1) {
            return stack[top--];
        }
        return 0;
    }

    int peek() {
        return (top != -1) ? stack[top] : 0;
    }

    public int calPoints(String[] operations) {
        stack = new int[operations.length];

        for (String op : operations) {
            if (op.equals("+")) {
                int last = pop();
                int secondLast = peek();
                push(last);
                push(last + secondLast);
            } else if (op.equals("D")) {
                push(2 * peek());
            } else if (op.equals("C")) {
                pop();
            } else {
                push(Integer.parseInt(op));
            }
        }

        int result = 0;
        for (int i = 0; i <= top; i++) {
            result += stack[i];
        }
        return result;
    }
}
