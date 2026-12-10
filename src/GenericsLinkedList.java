class Node1<T>{
    T data;
    Node1<T> next;
    Node1(T data){
        this.data = data;
        this.next = null;
    }
}

class SinglyLinkedList1<T>{
    Node1<T> head;
    void addLast(T value) {
        Node1<T> newNode = new Node1<>(value);

        if (head == null) {
            head = newNode;
        } else {
            Node1<T> current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }

        Node1<T> head;
        int size;
    }
    void printList(){
        Node1<T> current = head;
        while(current != null){
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}


public class GenericsLinkedList {
    public static void main(String[] args) {

SinglyLinkedList1<String> names = new SinglyLinkedList1();
names.addLast("Amy");
names.addLast("Ben");
names.addLast("Clara");


SinglyLinkedList1<Double> numbers = new SinglyLinkedList1<>();
numbers.addLast(5.5);
numbers.addLast(9.2);
numbers.addLast(14.0);

names.printList();
numbers.printList();


    }
}
