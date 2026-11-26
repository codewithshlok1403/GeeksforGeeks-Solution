class Solution {
    public ArrayList<Integer> preGreaterEle(int[] arr) {
        // code here
         Stack<Integer> st = new Stack<>();
    ArrayList<Integer> pge = new ArrayList<>();
    int n = arr.length;
    for (int i = 0; i <=n-1; i++) {
      while (st.size() > 0 && st.peek() <= arr[i]) {
        st.pop();
      }
      if (st.size() == 0)
        pge.add(-1);
      else {
        pge.add(st.peek());
      }
      st.push(arr[i]);
    }
    return pge;
    }
}
