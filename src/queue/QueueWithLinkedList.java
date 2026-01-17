package queue;

import java.util.LinkedList;

public class QueueWithLinkedList {
    LinkedList<Object> queue;

    public  QueueWithLinkedList(){
        this.queue = new LinkedList<>();
    }
    public void enqueue(Object item){
        this.queue.addFirst(item);
    }
    public Object dequeue(){
        if (this.isEmpty())
            throw new IllegalStateException("Queue is empty!");
        return this.queue.removeLast();
    }

    public boolean isEmpty(){
        return this.queue.isEmpty();
    }

    public static void main(String[] args) {
        QueueWithLinkedList queue = new QueueWithLinkedList();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue("Sina");

        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());

    }
}
