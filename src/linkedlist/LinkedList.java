package linkedlist;

public class LinkedList {
    private Node head;

    public void display() {
        Node currentNode = this.head;
        System.out.print("[");
        while (currentNode != null) {
            System.out.print(currentNode.data);
            System.out.print(", ");
            currentNode = currentNode.next;
        }
        System.out.print("\b\b]\n");
    }

    public void insertAtBeginning(Object data) {
        Node newNode = new Node(data);
        if (this.head != null) {
            newNode.next = this.head;
        }
        this.head = newNode;
    }

    public void insertAtEnd(Object data){
        Node newNode = new Node(data);
        if (this.head == null){
            this.head = newNode;
        }
        else {
            Node currentNode = this.head;
            while (currentNode.next != null){
                currentNode = currentNode.next;
            }
            currentNode.next = newNode;
        }
    }

    public void insertAfterNode(Object data, Node node){
        Node newNode = new Node(data);
        newNode.next = node.next;
        node.next = newNode;
    }

    public void deleteData(Object data){
        Node currentNode = this.head;
        Node pervNode = null;
        while (currentNode != null){
            if (currentNode.data == data){
                if (pervNode == null){
                    this.head = currentNode.next;
                } else {
                    pervNode.next = currentNode.next;
                }
                return;
            }
            pervNode = currentNode;
            currentNode = currentNode.next;
        }
    }


    public void reverse(){
        Node currentNode = this.head;
        Node pervNode = null;
        Node nextNode;
        while (currentNode != null){
            nextNode = currentNode.next;
            currentNode.next = pervNode;
            pervNode = currentNode;
            currentNode = nextNode;
        }
        this.head = pervNode;
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.insertAtBeginning(1);
        list.insertAtBeginning(12);
        list.insertAtBeginning("Sina");
        list.display();

        list.insertAtEnd(25);
        list.insertAtEnd(26);
        list.insertAtEnd(27);
        list.display();

        list.insertAfterNode("Insert after second node",list.head.next);
        list.display();

//        list.deleteData("Sina");
//        list.deleteData(12);
        list.deleteData(27);
        list.display();

        list.reverse();
        list.display();
    }
}
