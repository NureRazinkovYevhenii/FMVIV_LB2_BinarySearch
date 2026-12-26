public final class BinarySearch {
    /*@ public normal_behavior
      @ requires a != null;
      @ requires (\forall int i, j; 0 <= i && i < j &&
      @           j < a.length; a[i] <= a[j]);
      @ assignable \nothing;
      @ ensures \result == -1 ||
      @     (0 <= \result && \result < a.length &&
      @      a[\result] == key);
      @ ensures \result == -1 ==>
      @     (\forall int i; 0 <= i && i < a.length;
      @      a[i] != key);
      @*/
    public static int search(int[] a, int key) {
        int left = 0;
        int right = a.length;
        /*@ loop_invariant 0 <= left && left <= right &&
          @                right <= a.length;
          @ loop_invariant (\forall int i; 0 <= i && i < left;
          @                 a[i] < key);
          @ loop_invariant (\forall int i; right <= i &&
          @                 i < a.length; a[i] > key);
          @ assignable \nothing;
          @ decreases right - left;
          @*/
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (a[mid] < key) {
                left = mid + 1;
            } else if (a[mid] > key) {
                right = mid;
            } else {
                return mid;
            }
        }
        return -1;
    }
}
