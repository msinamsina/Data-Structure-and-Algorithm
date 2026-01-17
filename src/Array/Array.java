package Array;

import java.util.Arrays;

public class Array {
    public static int[] insertElement(int[] inputArray, int number, int index){
        int[] newArray = new int[inputArray.length + 1];

        for (int i = 0, j = 0; i < inputArray.length + 1; i++, j++) {
            if (i == index){
                newArray[i] = number;
                j--;
            }
            else {
                newArray[i] = inputArray[j];
            }
        }
        return newArray;
    }

    public static int[] deleteElement(int[] inputArray, int index){
        int[] newArray = new int[inputArray.length - 1];

        for (int i = 0, j = 0; i < inputArray.length - 1; i++, j++) {
            if (i == index){
                j++;
            }
            newArray[i] = inputArray[j];
        }
        return newArray;
    }

    public static void main(String[] args) {
        int[] sampleArray = {1,2,3,4,5};
        int[] newArray = insertElement(sampleArray, 10, 0);
        System.out.println(Arrays.toString(newArray));

        int[] sampleArray2 = {1,2,3,4,5};
        int[] newArray2 = deleteElement(sampleArray2, 1);
        System.out.println(Arrays.toString(newArray2));
    }
}
