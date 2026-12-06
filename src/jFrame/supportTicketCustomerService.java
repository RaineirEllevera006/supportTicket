package jFrame;

public class supportTicketCustomerService {

    class Ticket {

        String id;
        String name;
        String issue;

        Ticket(String id, String name, String issue) {
            this.id = id;
            this.name = name;
            this.issue = issue;
        }
    }

    class Node {

        Ticket data;
        Node next;

        Node(Ticket data) {
            this.data = data;
            this.next = null;
        }
    }

    class TicketQueue {

        private Node front = null;
        private Node rear = null;
        private int size = 0;

        int size() {
            return size;
        }

        boolean isEmpty() {
            return size == 0;
        }

        void enqueue(Ticket t) {
            Node newNode = new Node(t);
            if (rear == null) {
                front = newNode;
                rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
            size++;
        }

        Ticket dequeue() {
            if (front == null) {
                return null;
            }
            Ticket t = front.data;
            front = front.next;
            if (front == null) {
                rear = null;
            }
            size--;
            return t;
        }

        Ticket get(int position) {
            Node current = front;
            for (int i = 0; i < position; i++) {
                current = current.next;
            }
            return current.data;
        }

        int search(String id) {
            Node current = front;
            int position = 0;
            while (current != null) {
                if (current.data.id.equalsIgnoreCase(id)) {
                    return position;
                }
                current = current.next;
                position++;
            }
            return -1;
        }
        
        void bubbleSort() {
            if (front == null || front.next == null) {
                return;                  
            }
            boolean swapped;
            
            Node end = null;                          do {
                swapped = false;
                Node current = front;
                while (current.next != end) {
                    if (Integer.parseInt(current.data.id) > Integer.parseInt(current.next.data.id)) {
                        Ticket temp = current.data;           
                        current.data = current.next.data;     
                        current.next.data = temp;             
                        swapped = true;
                    }
                    current = current.next;
                }
                end = current;            
            } while (swapped);
        }
    }

    public static void main(String[] args) {

    }
}
