/* Structure of BST Node
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left = right = null;
    }
} */

class Solution {
  public void transformTree(Node root) {
    ArrayList<Node> arr = new ArrayList<>();
    inorder(root, arr);
    int sum = 0;
    for (int i = arr.size() - 1; i >= 0; i--) {
      int temp = arr.get(i).data;
      arr.get(i).data = sum;
      sum += temp;
    }
  }

  public static void inorder(Node root, ArrayList<Node> arr) {
    if (root == null)
      return;
    inorder(root.left, arr);
    arr.add(root);
    inorder(root.right, arr);
  }
}
