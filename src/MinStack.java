import java.util.*;
public class MinStack {

    private Stack<Integer> st;
    private Stack<Integer> min;
    public MinStack() {
        this.st = new Stack<>();
        this.min = new Stack<>();
    }

    public void push(int val) {
        st.push(val);
        if(min.isEmpty()){
            min.push(val);
        }else{
            min.push(Math.min(min.peek(),val));
        }
    }

    public void pop() {
        if(!st.isEmpty()) {
            st.pop();
            min.pop();
        }
    }

    public int top() {
        return st.isEmpty() ? 0 : st.peek();
    }

    public int getMin() {
        return min.isEmpty() ? 0 : min.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */