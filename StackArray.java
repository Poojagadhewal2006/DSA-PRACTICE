public class StackArray {
    int arr[];
    int size;
    int top;
    StackArray(int size){
        this.size=size;
        arr=new int[size];
        top = -1;
    }
    void push(int x){
        if(top==size-1){
            System.out.println("Stack Overflow");
            return;
        }
        arr[++top]=x;
    }
    void pop(){
        if(top == -1){
            System.out.println("Stack Underflow");
            return;
        }
        arr[top--]=arr[top];
//        System.out.println(arr[top--]);
    }
    void peek() {
        if (top == -1) {
            System.out.println("Empty Stack");
            return;
        }
        System.out.println(arr[top]);
    }
    public static void main(String[] args) {
        StackArray s = new StackArray(5);
        s.push(2);
        s.push(3);
        s.push(4);
        s.peek();
        s.pop();
        s.peek();
    }
}

