public final class QuickSort {
    private QuickSort() {
    }

    public static int quickSort(int[] arr, int low, int high, int depth) {
        if (low >= high) {
            return depth;
        }

        int capacity = high - low + 1;
        int[] lows = new int[capacity];
        int[] highs = new int[capacity];
        int[] depths = new int[capacity];
        int top = 0;
        int maxDepth = depth;

        lows[top] = low;
        highs[top] = high;
        depths[top] = depth;
        top++;

        while (top > 0) {
            top--;
            int currentLow = lows[top];
            int currentHigh = highs[top];
            int currentDepth = depths[top];

            if (currentLow >= currentHigh) {
                if (currentDepth > maxDepth) {
                    maxDepth = currentDepth;
                }
                continue;
            }

            if (currentDepth > maxDepth) {
                maxDepth = currentDepth;
            }

            int pivotIndex = partition(arr, currentLow, currentHigh);
            int leftLow = currentLow;
            int leftHigh = pivotIndex - 1;
            int rightLow = pivotIndex + 1;
            int rightHigh = currentHigh;
            int nextDepth = currentDepth + 1;

            if (rightLow <= rightHigh) {
                lows[top] = rightLow;
                highs[top] = rightHigh;
                depths[top] = nextDepth;
                top++;
            }

            if (leftLow <= leftHigh) {
                lows[top] = leftLow;
                highs[top] = leftHigh;
                depths[top] = nextDepth;
                top++;
            }
        }

        return maxDepth;
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[low];
        int i = low + 1;
        int j = high;

        while (i <= j) {
            while (i <= high && arr[i] <= pivot) {
                i++;
            }

            while (j >= low && arr[j] > pivot) {
                j--;
            }

            if (i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }

        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;
        return j;
    }
}