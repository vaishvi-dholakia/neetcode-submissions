class Solution {

    int top = -1;
    char[] stack;

    void push(char x) {
        if (top < stack.length - 1) {
            stack[++top] = x;
        }
    }

    char pop() {
        if (top != -1) {
            char popped = stack[top--];
            return popped;
        }
        return '\0';
    }

    public boolean isValid(String s) {

        stack = new char[s.length()];
        top = -1;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(' || ch == '[' || ch == '{') {
                push(ch);
            }

            else if (ch == ')' || ch == ']' || ch == '}') {

                if (top == -1) {
                    return false;
                }

                char popChar = pop();

                if (ch == ')' && popChar != '(') {
                    return false;
                }

                if (ch == ']' && popChar != '[') {
                    return false;
                }

                if (ch == '}' && popChar != '{') {
                    return false;
                }
            }
        }

        return top == -1;
    }
}