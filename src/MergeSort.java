public final class MergeSort {
    private MergeSort() {
    }

    public static void mergeSort(int[] arr) {
        if (arr.length < 2) {
            return;
        }

        int[] aux = new int[arr.length];
        mergeSort(arr, aux, 0, arr.length - 1);
    }

    private static void mergeSort(int[] arr, int[] aux, int left, int right) {
        if (left >= right) {
            return;
        }

        int middle = left + (right - left) / 2;
        mergeSort(arr, aux, left, middle);
        mergeSort(arr, aux, middle + 1, right);
        merge(arr, aux, left, middle, right);
    }

    private static void merge(int[] arr, int[] aux, int left, int middle, int right) {
        System.arraycopy(arr, left, aux, left, right - left + 1);

        int i = left;
        int j = middle + 1;
        int k = left;

        while (i <= middle && j <= right) {
            if (aux[i] <= aux[j]) {
                arr[k] = aux[i];
                k++;
                i++;
            } else {
                arr[k] = aux[j];
                k++;
                j++;
            }
        }

        while (i <= middle) {
            arr[k] = aux[i];
            k++;
            i++;
        }

        while (j <= right) {
            arr[k] = aux[j];
            k++;
            j++;
        }
    }
}