class Search {
  public static void main(String[] args) {
    int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13 };
    int index = binarySearch(arr, 11);
    if (index != -1)
      System.out.println("the target it found at position: " + index);
    else
      System.out.println("Target not found!");
  }

  // liear search
  static int linearSearch(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] == target)
        return i;
    }
    return -1;
  }

  // binarry search
  static int binarySearch(int[] arr, int target) {
    int s = 0;
    int e = arr.length;
    int mid = (s + e) / 2;

    for (int i = 0; i < e; i++) {
      System.out.println(mid);
      if (arr[mid] > target) {
        e = mid;
        mid = (s + e) / 2;
      } else if (arr[mid] < target) {
        s = mid;
        mid = (s + e) / 2;
      } else {
        return mid;
      }
    }
    return -1;
  }
}