public class Stack {
  int stack[] = new int[5];
  int top = 0;

  public void push(int data) {
    // over flow error handler
    // if (top > stack.length - 1) {
    // System.out.println("Stack is full");
    // }

    // dynamic size handler
    if (top == stack.length)
      increaseSize();
    stack[top] = data;
    top++;

  }

  public int pop() {
    int data = 0;
    if (isEmpty()) {
      System.out.println("Stack is empty");
    } else {
      top--;
      data = stack[top];
      stack[top] = 0;
      if (stack.length > 5 && top <= stack.length / 2) {
        descreaseSize();
      }
    }
    return data;
  }

  public int peek() {
    return stack[top - 1];
  }

  public boolean isEmpty() {
    return top == 0;
  }

  public int size() {
    return top;
  }

   public int mainSize() {
    return stack.length;
  }

  public void increaseSize() {
    int size = stack.length;
    int newStack[] = new int[size*2];

    for (int i = 0; i < top; i++) {
      newStack[i] = stack[i];
    }
    stack = newStack;
  }

  public void descreaseSize() {
    int size = stack.length;
    int newStack[] = new int[Math.max(5, Math.max(top, size / 2))];

    for (int i = 0; i < top; i++) {
      newStack[i] = stack[i];
    }
    stack = newStack;
  }

  public void show() {
    for (int n : stack) {
      System.out.print(n + " ");
    }
    System.out.println();
  }
}
