package tree;

public class Heap {
    private int[] heap;
    private int size;
    private int capacity;

    public Heap(int capacity) {
        this.size = 0;
        this.capacity = capacity;
        this.heap = new int[capacity];
    }

    public int getParentIndex(int index) {
        return (index - 1) / 2;
    }

    public int getLeftChildIndex(int index) {
        return 2 * index + 1;
    }

    public int getRightChildIndex(int index) {
        return 2 * index + 2;
    }

    public boolean hasParent(int index) {
        return index != 0;
    }

    public boolean hasLeftChild(int index) {
        return getLeftChildIndex(index) < this.size;
    }

    public boolean hasRightChild(int index) {
        return getRightChildIndex(index) < this.size;
    }

    public int parent(int index) {
        return this.heap[getParentIndex(index)];
    }

    public int leftChild(int index) {
        return this.heap[getLeftChildIndex(index)];
    }

    public int rightChild(int index) {
        return this.heap[getRightChildIndex(index)];
    }

    public void swap(int index1, int index2) {
        int tmp = this.heap[index1];
        this.heap[index1] = this.heap[index2];
        this.heap[index2] = tmp;
    }

    public void insert(int item) {
        if (this.size < this.capacity) {
            this.heap[this.size] = item;
            this.heapifyUp(this.size++);
        }
    }

    public int delete(){
        int root = this.heap[0];
        this.heap[0] = this.heap[--this.size];
        this.heapifyDown(0);
        return root;
    }

    public void heapifyUp(int index) {
        while (this.hasParent(index) && heap[index] < parent(index)) {
            swap(index, getParentIndex(index));
            index = getParentIndex(index);
        }
    }

    public void heapifyDown(int index){
        while (this.hasLeftChild(index)){
            int smallerChildIndex = this.getLeftChildIndex(index);
            if (hasRightChild(index) && this.leftChild(index) > this.rightChild(index)){
                smallerChildIndex = this.getRightChildIndex(index);
            }
            if (this.heap[index] < this.heap[smallerChildIndex]){
                break;
            }
            else {
                this.swap(index, smallerChildIndex);
            }
            index = smallerChildIndex;
        }
    }
    public void printHeap() {
        int tmp = 2;
        for (int i = 0; i < this.size; i++) {
            System.out.print(this.heap[i] + " (" + (i + 1) + ") ");
            if (tmp - 2 == i) {
                tmp = tmp * 2;
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        Heap minHeap = new Heap(100);

        minHeap.insert(9);
        minHeap.insert(10);
        minHeap.insert(11);
        minHeap.insert(8);
        minHeap.insert(1);
        minHeap.insert(-1);

        minHeap.printHeap();
        System.out.println();
        System.out.println();
        minHeap.delete();
        minHeap.printHeap();
    }
}
