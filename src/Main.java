
class Node{
    int data; // data value stored in this node
    Node next; // tail that points to the next node

    Node(int data){
        this.data = data; // instruction to store that value in the node
        this.next = null; //there is no next value yet
    }
}

class SinglyLinkedList{
    Node head; //references the first node in the list, and
   int size;

   SinglyLinkedList(){
    head = null;
    size = 0;

   }

    void addLast(int value){
        Node newNode = new Node(value);
        if(head == null){
            head = newNode;
        }else{
            Node current = head;
            while(current.next != null){
                current = current.next;

            }
            current.next = newNode;

        }
        size++;
    }

    void printList(){
       Node current = head;
       while(current != null){
           System.out.print(current.data + " -> ");
           current = current.next;
       }
        System.out.println("null");
    }
}




public class Main{



    public static void main(String[] args) {
        SinglyLinkedList l = new SinglyLinkedList();
        l.addLast(6);
        l.addLast(20);
        l.addLast(3);
        l.printList();

    }
}