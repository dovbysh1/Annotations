package app;

import java.util.Random;

public class ArrayUtils {

    @Author(firstName = "John", lastName = "Smith", email = "john@example.com")
    @MethodInfo(
            name = "mergeSort",
            returnType = "void",
            description = "Сортування масиву методом злиття",
            version = "2.0"
    )
    public static void mergeSort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Масив не може бути null");
        }
        if (array.length < 2) {
            return;
        }
        mergeSort(array, 0, array.length - 1);
    }

    private static void mergeSort(int[] array, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(array, left, mid);
            mergeSort(array, mid + 1, right);
            merge(array, left, mid, right);
        }
    }

    private static void merge(int[] array, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];

        System.arraycopy(array, left, leftArray, 0, n1);
        System.arraycopy(array, mid + 1, rightArray, 0, n2);

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (leftArray[i] <= rightArray[j]) {
                array[k++] = leftArray[i++];
            } else {
                array[k++] = rightArray[j++];
            }
        }

        while (i < n1) {
            array[k++] = leftArray[i++];
        }

        while (j < n2) {
            array[k++] = rightArray[j++];
        }
    }

    @Author(firstName = "Mary", lastName = "Williams")
    @MethodInfo(
            name = "binarySearch",
            returnType = "int",
            description = "Бінарний пошук у відсортованому масиві"
    )
    public static int binarySearch(int[] array, int target) {
        if (array == null) {
            throw new IllegalArgumentException("Масив не може бути null");
        }
        return binarySearch(array, target, 0, array.length - 1);
    }

    private static int binarySearch(int[] array, int target, int left, int right) {
        if (left > right) {
            return -1;
        }

        int mid = left + (right - left) / 2;
        if (array[mid] == target) {
            return mid;
        } else if (array[mid] < target) {
            return binarySearch(array, target, mid + 1, right);
        } else {
            return binarySearch(array, target, left, mid - 1);
        }
    }

    @Author(firstName = "James", lastName = "White", email = "james@example.com")
    @MethodInfo(
            name = "generateRandomArray",
            returnType = "int[]",
            description = "Генерація масиву випадкових чисел"
    )
    public static int[] generateRandomArray(int size, int bound) {
        if (size <= 0 || bound <= 0) {
            throw new IllegalArgumentException("Розмір та межа повинні бути більше 0");
        }
        Random random = new Random();
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(bound);
        }
        return array;
    }

    @Author(firstName = "Barry", lastName = "Allen")
    @MethodInfo(
            name = "printArray",
            returnType = "void",
            description = "Виведення масиву у консоль"
    )
    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i != array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
