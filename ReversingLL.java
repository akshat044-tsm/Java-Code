import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        
    }
}
class LinkedList {
    public Node head;
    public Node tail;

    public void addFirst(int data) {
        Node newNode = new Node(data);
         if(head == null) {
            head = tail = newNode;
            return;
         }
        newNode.next = head;
        head = newNode;
    }
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }
}

public class ReversingLL {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements in linked list:");
        int n = sc.nextInt();
        System.out.println("Enter linked list elements:");
        for(int i = 0; i < n; i++){
            int val = sc.nextInt();
            list.addLast(val);
        }
        
        Node newHead = reverseLL(list.head);
        printList(newHead);

    }
    public static Node reverseLL(Node head){
        Node prev = null;
        Node curr = head;
        while(curr != null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
    public static void printList(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
