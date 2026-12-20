public class Main {

  public static void main(String[] args) {

    // System.out.println("===================Linked List End===============");
    // LinkedList list = new LinkedList();
    // list.insert(12);
    // list.insert(18);
    // list.insert(14);
    // list.insert(13);
    // list.insertAtStart(20);
    // list.insertAtStart(50);
    // list.insertAt(1, 60);
    // list.deleteAt(1);
    // list.show();
    // System.out.println("===================Linked List End===============");

    // System.out.println("===================Stack Start===============");
    // Stack stack = new Stack();
    // stack.push(10);
    // stack.pop();
    // stack.pop();
    // System.out.println("Size of stack is: " + stack.mainSize());
    // stack.show();
    // System.out.println("===================Stack End===============");

    // System.out.println("===================Queue Start===============");
    // Queue q = new Queue();
    // q.enqueue(30);
    // q.enqueue(70);
    // q.enqueue(40);
    // q.dequeue();
    // q.dequeue();
    // q.dequeue();
    // q.dequeue();
    // q.dequeue();
    // q.enqueue(430);
    // q.enqueue(440);
    // q.enqueue(440);
    // q.enqueue(440);
    // q.enqueue(440);
    // System.out.println("Size of queue is: " + q.getSize());
    // q.show();
    // System.out.println("===================Queue End===============");

     System.out.println("===================Binary Search Tree Start===============");
     BinarySearchTree tree = new BinarySearchTree();
     tree.insert(3);
     tree.insert(19);
     tree.insert(4);
     tree.insert(9);
     tree.insert(10);
     tree.insert(23);
     tree.insert(17);
     tree.inOrder();
    System.out.println("====================Binary Search Tree End=================");

  }
}
