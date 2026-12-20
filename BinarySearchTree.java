public class BinarySearchTree {
  TreeNode root;

  public void insert(int data) {
    root = insertRec(root, data);
  }

  private TreeNode insertRec(TreeNode root, int data) {
    if (root == null) {
      root = new TreeNode(data);
    } else if (data > root.data) {
      root.right = insertRec(root.right, data);
    } else if (data < root.data) {
      root.left = insertRec(root.left, data);
    }

    return root;
  }

  public void inOrder() {
    inOrderRec(root);
    System.out.println();
  }

  private void inOrderRec(TreeNode root) {
    if (root == null) {
      return;
    }

    System.out.print(root.data + " ");
    inOrderRec(root.left);
    inOrderRec(root.right);
  }
}
