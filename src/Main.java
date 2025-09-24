//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Queue q1 = new Queue(3);
        q1.enqueue(10);
        q1.enqueue(20);
        q1.enqueue(30);
        q1.display();

        System.out.println("\n" + q1.dequeue() + " from queue");
        q1.display();


        LLQueue q2 = new LLQueue();
        q2.enqueue(7);
        q2.enqueue(60);
        q2.enqueue(32);
        q2.display();

        q2.dequeue();
        q2.display();

    }
}