public class LinkedList {
  Node head;

  public void show() {
    if (head == null) {
      System.out.println("List is empty");
    } else {
      while (head.next != null) {
        System.out.print(head.data + " ");
        head = head.next;
      }
      System.out.println(head.data + " ");
    }
  }

  public void insert(int data) {
    Node node = new Node();
    node.data = data;
    node.next = null;

    if (head == null) {
      head = node;
    } else {
      Node n = head;
      while (n.next != null) {
        n = n.next;
      }
      n.next = node;
    }
  }

  public void insertAtStart(int data) {
    if (head.next == null) {
      insert(data);
    } else {
      Node node = new Node();
      node.data = data;
      node.next = head;

      head = node;
    }
  }

  public void insertAt(int index, int data) {
    if (index == 0)
      insertAtStart(data);
    else {
      Node node = new Node();
      node.data = data;
      Node n = head;
      int p = 1;
      while (n.next != null && p != index) {
        p++;
        n = n.next;
      }
      node.next = n.next;
      n.next = node;
    }
  }

  public void deleteAt(int index){
    if(index == 0 ) head = head.next;
    else {
      Node n = head;
      for (int i=1; i<index; i++)
      {
        n = n.next;
      }
     n.next = n.next.next;
    }
  }
}