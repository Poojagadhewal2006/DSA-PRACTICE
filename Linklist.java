public class Linklist {
    Node head;
    class Node {
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    //ADD INSERT BEGGNING
    void insert(int data){
        Node newnode = new Node(data);
        newnode.next = head;
        head = newnode;
    }

    // add AT END
    void insertend(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
            return;
        }
        Node temp =head;
        while(temp.next!=null){
            temp=temp.next;

        }
        temp.next=newnode;

    }

    // delete end node from linked list
    void deleteend(){
        while(head==null || head.next==null) {

            head=null;
            return;
        }
        Node temp=head;
        while(temp.next.next!=null){
            // System.out.println(temp.next.data);
            temp=temp.next.next;
        
        }
        
        
        temp.next=null;
    }

    // reverse linked list
    void reverse(){
        Node curr = head;
        Node prev = null;
        while(curr != null){
            Node Next = curr.next;
            curr.next=prev;
            prev = curr;
            curr = Next;
        }
        head = prev;
    }

    // find middle no.
    void middle(){
        Node slow = head;
        Node fast = head;
        while (slow.next != null && fast.next != null) { 
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println(slow.data);
    }

    // to check cycle or not
    void cycle(){
        Node slow =head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow=slow.next;
            fast=fast.next.next;
            if(fast == slow){
                System.out.println("has cycle");
            }
        }
        System.out.println("not cycle");
    }

    // to display
    void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" -->  ");
            temp=temp.next;
        }
        System.out.println("null");
    }
    
    public static void main(String[] args) {
        Linklist list=new Linklist();
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.display();
        list.insertend(40);
        list.display();
        list.deleteend();
        list.display();
        list.reverse();
        list.display();
        list.middle();
        list.display();
        list.cycle();
        list.display();

    }
    
}