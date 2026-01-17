package queue;

public class Queue {
    private int front;
    private int rear;
    private Object[] queue;

    public Queue(int queueLength){
        this.front = 0;
        this.rear = -1;
        this.queue = new Object[queueLength];
    }

    public void enqueue(Object item){
        if (this.isFull()){
            throw new IllegalStateException("Queue is full!");
        }
        this.rear = ++this.rear % this.queue.length;
        this.queue[this.rear] = item;
    }

    public Object dequeue(){
        if (this.isEmpty()){
            throw new IllegalStateException("Queue is empty!");
        }
        Object res = this.queue[this.front];
        this.front = ++this.front % this.queue.length;
        return res;
    }

    public boolean isFull(){
        return (this.front + this.rear + 1) == this.queue.length;
    }

    public boolean isEmpty(){
        return (this.front + this.rear) == -1;
    }

    public static void main(String[] args) {
        Queue q = new Queue(3);
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        System.out.println(q.dequeue());
        q.enqueue(4);
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
        q.enqueue(5);
        q.enqueue(6);
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
    }
}
