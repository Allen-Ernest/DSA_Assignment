public class LinkedList {
    public static void main(String[] args) {
        Node head = new Node(5);
        head.next = new Node(7);
        head.next.next = new Node(9);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(3);

        System.out.println("Original List:");
        display(head);

        // Insert 2 after 7
        Node temp = head;
        while (temp != null) {
            if (temp.data == 7) {
                Node newNode = new Node(2);
                newNode.next = temp.next;
                temp.next = newNode;
                break;
            }
            temp = temp.next;
        }

        System.out.println("After inserting 2 after 7:");
        display(head);

        // Remove node 4
        temp = head;
        while (temp.next != null) {
            if (temp.next.data == 4) {
                temp.next = temp.next.next;
                break;
            }
            temp = temp.next;
        }

        System.out.println("After removing 4:");
        display(head);
    }

    public static void display(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    }

class Node {
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}
