class MinStack {
    int top = -1;
    int stack[] ;
    int minstack[] ;
    public MinStack() {
       stack = new int[1000];
       minstack = new int[1000]; 
    }
    
    public void push(int val) {
        if(top<stack.length-1){
            top++;
            stack[top] = val;

            if(top==0){
                minstack[top] = val;
            }
            else{
                if(val<minstack[top-1]){
                    minstack[top]=val;
                }
                else{
                    minstack[top]=minstack[top-1];
                }
            }
        }
    }
    
    public void pop() {
        if(top!=-1){
            top--;
        }
    }
    
    public int top() {
        return stack[top];
    }
    
    public int getMin() {
        return minstack[top];
    }
}
