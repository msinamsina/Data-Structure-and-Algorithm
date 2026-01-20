package tree;

public class BinarySearchTree {
    Node root;
    public BinarySearchTree(){
        this.root = null;
    }

    public void insert(int item){
        this.root = insertRecursive(this.root, item);
    }

    Node insertRecursive(Node root, int item){
        if (root == null){
            root = new Node(item);
        }
        else if (root.data < item){
            root.right = insertRecursive(root.right, item);
        }
        else {
            root.left = insertRecursive(root.left, item);
        }
        return root;
    }

    public void inorder(){
        inorderRecursive(this.root);
    }

    void inorderRecursive(Node root){
        if (root != null){
            inorderRecursive(root.left);
            System.out.println(root.data);
            inorderRecursive(root.right);
        }
    }

    public void preorder(){
        preorderRecursive(this.root);
    }

    void preorderRecursive(Node root){
        if (root != null){
            System.out.println(root.data);
            preorderRecursive(root.left);
            preorderRecursive(root.right);
        }
    }

    public void postorder(){
        postorderRecursive(this.root);
    }

    void postorderRecursive(Node root){
        if (root != null){
            postorderRecursive(root.left);
            postorderRecursive(root.right);
            System.out.println(root.data);
        }
    }

    void delete(int item){
        deleteRecursive(this.root, item);
    }

    Node deleteRecursive(Node root, int item){
        if (root == null){
            return root;
        }
        if (root.data > item){
            root.left = deleteRecursive(root.left, item);
        }
        else if (root.data < item){
            root.right = deleteRecursive(root.right, item);
        }
        else {
            if (root.left == null){
                return root.right;
            }
            if (root.right == null){
                return root.left;
            }

            Node minVal = findMin(root.right);
            root.data = minVal.data;
            root.right = deleteRecursive(root.right, minVal.data);
        }
        return root;
    }

    public Node search(int item){
        return this.searchRecursive(this.root, item);
    }

    Node searchRecursive(Node root, int item){
        if (root.data < item){
            return search(root.left.data);
        }
        else if (root.data > item){
            return search(root.right.data);
        }
        else {
            return root;
        }
    }

    public Node findMin(Node node){
        if (node.left != null){
            return findMin(node.left);
        }
        return node;
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(4);
        bst.insert(3);
        bst.insert(10);
        bst.insert(8);
        bst.insert(6);
        bst.insert(1);
        bst.insert(2);

        bst.inorder();

        System.out.println(bst.findMin(bst.root).data);

        System.out.println(bst.search(4).data);

        bst.delete(4);

        System.out.println("================");
        System.out.println("Inorder");
        bst.inorder();
        System.out.println("================");
        System.out.println("Preorder");
        bst.preorder();
        System.out.println("================");
        System.out.println("Postorder");
        bst.postorder();
    }
}
