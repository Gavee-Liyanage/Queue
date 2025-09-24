public class LLQueue {
    Node front;
    Node rear;

    public LLQueue() {
        this.front = null;
        this.rear = null;
    }

    public boolean isEmpty() {
        return (front == null);
    }

    public void enqueue(int data) {
        Node newNode = new Node(data);

        if (rear == null) {
            front = rear = newNode;
            System.out.println(data + " enqueued to queue");
            return;
        }

        rear.next = newNode;
        rear = newNode;
        System.out.println(data + " enqueued to queue");
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty, cannot dequeue");
            return -1;
        }

        int qdata = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        System.out.println("\n" + qdata + " dequeued from queue");
        return qdata;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        Node temp = front;
        System.out.print("Queue elements: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
