public class Queue {

    int[] arr;
    int rear;
    int front;
    int capacity;
    int size;

    public Queue(int capacity) {

        this.capacity=capacity;
        arr = new int[capacity];
        front = 0;
        rear = 0;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;

    }
    public void enqueue(int data) {

        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }
        arr[rear%capacity] = data;
        rear++;
        size++;
        System.out.println("Enqueued: " + data);
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return 0;
        }
        int fdata = arr[front];
        front++;
        size--;
        return fdata;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
        }
        for (int i = front; i < rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }


}
