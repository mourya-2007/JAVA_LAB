import java.util.*;

class main {
    static class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null, tail = null;

        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int x = sc.nextInt();
        int y = sc.nextInt();

        Node first = new Node(x);

        if (head == null) {
            head = tail = first;
        } else {
            first.next = head;
            head.prev = first;
            head = first;
        }

        Node last = new Node(y);

        if (tail == null) {
            head = tail = last;
        } else {
            tail.next = last;
            last.prev = tail;
            tail = last;
        }

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();

        temp = tail;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
    }
}