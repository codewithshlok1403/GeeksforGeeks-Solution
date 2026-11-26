class Solution {
  public ArrayList<Integer> nextLargerElement(int[] arr) {
    // code here
    Stack<Integer> st = new Stack<>();
    ArrayList<Integer> nge = new ArrayList<>();
    int n = arr.length;
    for (int i = n - 1; i >= 0; i--) {
      while (st.size() > 0 && st.peek() <= arr[i]) {
        st.pop();
      }
      if (st.size() == 0)
        nge.add(-1);
      else {
        nge.add(st.peek());
      }
      st.push(arr[i]);
    }
    Collections.reverse(nge);
    return nge;
  }
}
