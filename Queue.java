public class Queue {
  int cap = 5;
  int queue[] = new int[cap];
  int size;
  int f;
  int r;

  public void enqueue(int data) {
    if (getSize() == cap) {
      System.out.println("Queue is full");
      return;
    }
    queue[r] = data;
    r = (r + 1) % cap;
    size++;
  }

  public void dequeue() {
    if(isEmpty()) {
      System.out.println("Quee is empty");
      return;
    }
    queue[f] = 0;
    f = (f + 1) % cap;
    size--;
  }

  public void show() {
    for (int i = 0; i < size; i++) {
      System.out.print(queue[(f + i) % cap] + " ");
    }
    System.out.println();
  }

  public int getSize() {
    return size;
  }

  public boolean isEmpty() {
    return getSize() == 0;
  }
}
