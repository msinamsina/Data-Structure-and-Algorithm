package sort;

import java.util.Arrays;

public class Sorting {
    public static int[] insetSort(int[] arr){
        for (int i = 1; i <arr.length; i++) {
            int tmp = arr[i];
            int j;
            for (j = i - 1 ; j >= 0 ; j--) {
                if (tmp < arr[j]){
                    arr[j + 1]  = arr [j];
                }
                else {
                    break;
                }
            }
            arr[j + 1] = tmp;
        }
        return arr;
    }

    public static int[] bubbleSort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if(arr[j] > arr[j+1]){
                    int tmp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = tmp;
                }
            }
        }
        return arr;
    }

    public static int[] mergeSort(int[] arr){
        if (arr.length == 2){
            if (arr[0] > arr[1]){
                int tmp = arr[0];
                arr[0] = arr[1];
                arr[1] = tmp;
            }
            return arr;
        }
        else if (arr.length == 1){
            return arr;
        }
        int mid = arr.length / 2;
        int[] left, right;
        left = new int[mid];
        right = new int[arr.length - mid];
        System.arraycopy(arr, 0, left, 0, arr.length / 2);
        System.arraycopy(arr, mid, right, 0, arr.length - mid);
        left = mergeSort(left);
        right = mergeSort(right);
        return merge(left, right);
    }

    public static int[] merge(int[] left, int[] right){
        int[] mergedArray = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length){
            if (left[i] > right[j]){
                mergedArray[k] = right[j];
                j++;
            }
            else {
                mergedArray[k] = left[i];
                i++;
            }
            k++;
        }
        while (i < left.length){
            mergedArray[k] = left[i];
            i++;
            k++;
        }
        while (j < right.length){
            mergedArray[k] = right[j];
            j++;
            k++;
        }

        return mergedArray;
    }


    public static int[] quickSort(int[] arr){
        quickSortUtil(arr, 0, arr.length - 1);
        return arr;
    }

    public static void quickSortUtil(int[] arr, int low, int high){
        if (low < high){
            int pivotIndex = partition(arr, low, high);
            quickSortUtil(arr, low, pivotIndex - 1);
            quickSortUtil(arr, pivotIndex, high);
        }
    }

    public static int partition(int[] arr, int low, int high){
        int pivot = arr[high];
        int i = low;

        for (int j = low; j < high; j++) {
            if (pivot > arr[j]){
                int tmp = arr[j];
                arr[j] = arr[i];
                arr[i]=tmp;
                i++;
            }
        }
        int tmp = arr[i];
        arr[i] = arr[high];
        arr[high] = tmp;
        return i;
    }

    public static void main(String[] args) {

        int[] inputArray = {12, 14, 3, 9, 0, 33, 11};
        System.out.println("Input Array:");
        System.out.println(Arrays.toString(inputArray));
        System.out.println("Insert Sort");
        System.out.println(Arrays.toString(insetSort(inputArray)));
        inputArray = new int[]{12, 14, 3, 9, 0, 33, 11};
        System.out.println("bubble Sort");
        System.out.println(Arrays.toString(bubbleSort(inputArray)));
        inputArray = new int[]{12, 14, 3, 9, 0, 33, 11};
        System.out.println("merge Sort");
        System.out.println(Arrays.toString(mergeSort(inputArray)));
        inputArray = new int[]{12, 14, 3, 9, 0, 33, 11};
        System.out.println("Quick Sort");
        System.out.println(Arrays.toString(quickSort(inputArray)));
    }
}
