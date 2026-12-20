public class Sorting {
  public static void main(String[] args) {
    int[] arr = { 200, 0, 178, 5, 4, 3, 2, 1, 3, 5, 20, 28, 40, 73, 190 };
    // int[] sortedArr = bubbleSort(arr);

    // System.out.println("Bubble sort");
    // for (int num : sortedArr) {
    // System.out.print(num + " ");
    // }
    // System.out.println();

    // System.out.println("Selection sort");
    // int[] selectArr = selectionSort(arr);
    // for (int num : selectArr) {
    // System.out.print(num + " ");
    // }
    // System.out.println();

    // System.out.println("Insertion sort");
    // int[] insArr = insertionSort(arr);
    // for (int num : insArr) {
    // System.out.print(num + " ");
    // }
    // System.out.println();

    // System.out.println("Quick sort");
    // int[] quickArr = quickSort(arr);
    // for (int num : quickArr) {
    // System.out.print(num + " ");
    // }
    // System.out.println();

    System.out.println("Merge sort");
    int[] mergeArr = mergeSort(arr);
    for (int num : mergeArr) {
      System.out.print(num + " ");
    }
    System.out.println();
  }

  private static int[] bubbleSort(int[] arr) {
    // int temp
    int len = arr.length;
    // int[] newArr;
    int steps = 0;
    int temp;
    for (int i = 0; i < len; i++) {
      for (int j = 0; j < len - 1; j++) {
        steps++;
        if (arr[i] < arr[j]) {
          temp = arr[i];
          arr[i] = arr[j];
          arr[j] = temp;
        }
      }
    }

    System.out.println(steps);
    return arr;
  }

  private static int[] selectionSort(int[] arr) {
    int len = arr.length;
    int minIn = -1;
    int temp;
    int steps = 0;

    for (int i = 0; i < len; i++) {
      minIn = i;
      for (int j = i; j < len; j++) {
        if (arr[minIn] > arr[j]) {
          minIn = j;
        }
        // System.out.println("Minimum value loop: " + arr[minIn] + " " + arr[i]);
      }
      steps++;
      temp = arr[minIn];
      arr[minIn] = arr[i];
      arr[i] = temp;
    }

    System.out.println(steps);

    // System.out.println("Minimum value: " + minV);
    return arr;
  }

  private static int[] insertionSort(int[] arr) {
    int len = arr.length;
    int steps = 0;
    int key;

    for (int i = 1; i < len; i++) {
      // if(arr[i] > arr[i+1])
      // {
      // temp = arr[i];
      // arr[i] = arr[i+1];
      // arr[i+1] = temp;
      // }
      steps++;
      int j = i - 1;
      key = arr[i];
      while (arr[j] > key && j >= 0) {
        key = arr[j];
        arr[j + 1] = arr[j];
        j--;
      }
      arr[j + 1] = key;
    }

    System.out.println(steps);
    return arr;
  }

  // Quick sort Algorithm start
  private static int[] quickSort(int[] arr) {
    return qickSortAlg(arr, 0, arr.length - 1);
  }

  private static int[] qickSortAlg(int[] arr, int low, int high) {
    if (low < high) {
      int pi = partition(arr, low, high);
      qickSortAlg(arr, low, pi - 1);
      qickSortAlg(arr, pi + 1, high);
    }

    return arr;
  }

  private static int partition(int[] arr, int low, int high) {
    int pivot = arr[high];
    int i = low - 1;

    for (int j = low; j < high; j++) {
      if (arr[j] < pivot) {
        i++;
        swap(arr, i, j);
      }
    }

    swap(arr, i + 1, high);

    return i + 1;
  }
  // Quick sort Algorithm ends

  // Merge Sort Algorithm start
  private static int[] mergeSort(int[] arr) {
    return mergeSortAlg(arr, 0, arr.length - 1);
  }

  private static int[] mergeSortAlg(int[] arr, int left, int right) {
    if (left < right) {
      int mid = (left + right) / 2;
      mergeSortAlg(arr, left, mid);
      mergeSortAlg(arr, mid + 1, right);
      mergeEngine(arr, left, mid, right);
    }

    return arr;
  }

  private static void mergeEngine(int[] arr, int left, int mid, int right) {
    // int[] leftCopy = Arrays.copyOfRange(arr, left, mid + 1);
    // int[] rightCopy = Arrays.copyOfRange(arr, mid + 1, right + 1);
    int n1 = mid - left + 1, n2 = right - mid;
    int leftCopy[] = new int[n1], rightCopy[] = new int[n2];

    for (int x = 0; x < n1; x++) {
      leftCopy[x] = arr[left + x];
    }

    for (int x = 0; x < n2; x++) {
      rightCopy[x] = arr[mid + 1 + x];
    }

    int l = 0, r = 0, k = left;

    while (l < leftCopy.length && r < rightCopy.length) {
      if (leftCopy[l] <= rightCopy[r]) {
        arr[k++] = leftCopy[l++];
      } else {
        arr[k++] = rightCopy[r++];
      }
    }

    while (l < leftCopy.length)
      arr[k++] = leftCopy[l++];
    while (r < rightCopy.length)
      arr[k++] = rightCopy[r++];
  }
  // Merge Sort Algorithm end


  // utils
  private static void swap(int[] arr, int x, int y) {
    int temp = arr[x];
    arr[x] = arr[y];
    arr[y] = temp;
  }
}
