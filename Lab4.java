import java.util.Arrays;

public class Lab4 {
    
    public static void findMinMaxIndexes(double[] arr, int[] result) {
        if (arr == null || arr.length == 0) {
            result[0] = -1;
            result[1] = -1;
            return;
        }
        
        int minIndex = 0;
        int maxIndex = 0;
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[minIndex]) {
                minIndex = i;
            }
            if (arr[i] > arr[maxIndex]) {
                maxIndex = i;
            }
        }
        
        result[0] = minIndex;
        result[1] = maxIndex;
    }
    
    public static void invertArray(double[] arr) {
        if (arr == null) return;
        
        for (int i = 0; i < arr.length / 2; i++) {
            double temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
    }
    
    public static void smoothArrayVariant3(double[] arr) {
        if (arr == null) return;
        
        double sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            arr[i] = sum / (i + 1);
        }
    }
    
    public static void smoothArrayVariant4(double[] arr) {
        if (arr == null || arr.length <= 1) return;
        
        double[] original = Arrays.copyOf(arr, arr.length);
        for (int i = 1; i < arr.length; i++) {
            arr[i] = (original[i - 1] + original[i]) / 2.0;
        }
    }
    
    public static void smoothArrayVariant5(double[] arr) {
        if (arr == null || arr.length == 0) return;
        
        double[] original = Arrays.copyOf(arr, arr.length);
        
        if (arr.length > 1) {
            arr[0] = (original[0] + original[1]) / 2.0;
        }
        
        for (int i = 1; i < arr.length - 1; i++) {
            arr[i] = (original[i - 1] + original[i] + original[i + 1]) / 3.0;
        }
        
        if (arr.length > 1) {
            arr[arr.length - 1] = (original[arr.length - 2] + original[arr.length - 1]) / 2.0;
        }
    }
    
    public static int removeElements(int[] arr, int x) {
        if (arr == null) return 0;
        
        int newSize = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != x) {
                arr[newSize++] = arr[i];
            }
        }
        return newSize;
    }
    
    public static int removeExtraElements(double[] arr) {
        if (arr == null || arr.length == 0) return 0;
        
        int newSize = 1;
        double lastKept = arr[0];
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > lastKept) {
                arr[newSize] = arr[i];
                lastKept = arr[i];
                newSize++;
            }
        }
        return newSize;
    }
    
    public static int duplicateElements(int[] arr, int x) {
        if (arr == null) return 0;
        
        int count = 0;
        for (int value : arr) {
            if (value == x) {
                count++;
            }
        }
        
        int newSize = arr.length + count;
        int[] newArr = new int[newSize];
        
        int index = 0;
        for (int value : arr) {
            newArr[index++] = value;
            if (value == x) {
                newArr[index++] = value;
            }
        }
        
        System.arraycopy(newArr, 0, arr, 0, newSize);
        return newSize;
    }
    
    public static void sortArray(double[] arr) {
        if (arr == null) return;
        Arrays.sort(arr);
    }
    
    public static int[] createIndexArray(double[] arr) {
        if (arr == null) return new int[0];
        
        Integer[] indices = new Integer[arr.length];
        for (int i = 0; i < arr.length; i++) {
            indices[i] = i;
        }
        
        Arrays.sort(indices, (i, j) -> Double.compare(arr[i], arr[j]));
        
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = indices[i];
        }
        return result;
    }
    
    public static void arrangeLikeBell(double[] arr) {
        if (arr == null) return;
        
        double[] sorted = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sorted);
        
        int left = 0;
        int right = arr.length - 1;
        int index = 0;
        
        while (left <= right) {
            if (left == right) {
                arr[index] = sorted[left];
            } else {
                arr[index++] = sorted[left++];
                arr[index++] = sorted[right--];
            }
        }
    }
    
    public static void splitByIndex(double[] a, double[] b, double[] c) {
        if (a == null) return;
        
        int bIndex = 0;
        int cIndex = 0;
        
        for (int i = 0; i < a.length; i++) {
            if (i % 2 == 0) {

                if (bIndex < b.length) {
                    b[bIndex++] = a[i];
                }
            } else {

                if (cIndex < c.length) {
                    c[cIndex++] = a[i];
                }
            }
        }
    }
    
    public static void splitByParity(int[] a, int[] b, int[] c) {
        if (a == null) return;
        
        int bIndex = 0;
        int cIndex = 0;
        
        for (int value : a) {
            if (value % 2 == 0) {

                if (bIndex < b.length) {
                    b[bIndex++] = value;
                }
            } else {

                if (cIndex < c.length) {
                    c[cIndex++] = value;
                }
            }
        }
    }
    
    public static void printArray(double[] arr, String name) {
        System.out.print(name + ": [");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("%.2f", arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    
    public static void printArray(int[] arr, String name) {
        System.out.print(name + ": [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Демонстрация работы с массивами ===\n");
        
        double[] arrayA = {3.5, 1.2, 4.8, 2.1, 5.9};
        double[] arrayB = {7.1, 2.5, 6.3, 9.8, 4.2, 1.7};
        double[] arrayC = {8.4, 3.6, 7.2, 5.1, 9.3, 2.8, 6.5};
        
        int[] intArrayA = {3, 7, 2, 8, 5, 2, 9};
        int[] intArrayB = {4, 1, 6, 3, 8, 2, 7, 5};
        int[] intArrayC = {9, 2, 5, 7, 1, 8, 3, 6, 4};
        
        System.out.println("Вариант 1: Поиск min/max индексов");
        int[] result1 = new int[2];
        findMinMaxIndexes(arrayA, result1);
        System.out.printf("Массив A: min индекс = %d, max индекс = %d\n", result1[0], result1[1]);
        
        System.out.println("\nВариант 2: Инвертирование массива");
        double[] arrayA2 = Arrays.copyOf(arrayA, arrayA.length);
        printArray(arrayA2, "До инвертирования");
        invertArray(arrayA2);
        printArray(arrayA2, "После инвертирования");
        
        System.out.println("\nВариант 3: Сглаживание (среднее первых K)");
        double[] arrayA3 = Arrays.copyOf(arrayA, arrayA.length);
        printArray(arrayA3, "До сглаживания");
        smoothArrayVariant3(arrayA3);
        printArray(arrayA3, "После сглаживания");
        
        System.out.println("\nВариант 4: Сглаживание (полусумма соседних)");
        double[] arrayA4 = Arrays.copyOf(arrayA, arrayA.length);
        printArray(arrayA4, "До сглаживания");
        smoothArrayVariant4(arrayA4);
        printArray(arrayA4, "После сглаживания");
        
        System.out.println("\nВариант 5: Сглаживание (среднее с соседними)");
        double[] arrayA5 = Arrays.copyOf(arrayA, arrayA.length);
        printArray(arrayA5, "До сглаживания");
        smoothArrayVariant5(arrayA5);
        printArray(arrayA5, "После сглаживания");
        
        System.out.println("\nВариант 6: Удаление элементов");
        int[] arrayA6 = Arrays.copyOf(intArrayA, intArrayA.length);
        printArray(arrayA6, "До удаления");
        int newSize6 = removeElements(arrayA6, 2);
        System.out.print("После удаления (2): [");
        for (int i = 0; i < newSize6; i++) {
            System.out.print(arrayA6[i] + (i < newSize6 - 1 ? ", " : ""));
        }
        System.out.println("], новый размер: " + newSize6);
        
        System.out.println("\nВариант 7: Удаление лишних элементов");
        double[] arrayA7 = {5.5, 2.5, 4.6, 7.2, 5.8, 9.4};
        printArray(arrayA7, "До удаления");
        int newSize7 = removeExtraElements(arrayA7);
        System.out.print("После удаления: [");
        for (int i = 0; i < newSize7; i++) {
            System.out.print(arrayA7[i] + (i < newSize7 - 1 ? ", " : ""));
        }
        System.out.println("], новый размер: " + newSize7);
        
        System.out.println("\nВариант 8: Дублирование элементов");
        int[] arrayA8 = Arrays.copyOf(intArrayA, intArrayA.length);
        printArray(arrayA8, "До дублирования");
        int newSize8 = duplicateElements(arrayA8, 2);
        System.out.print("После дублирования (2): [");
        for (int i = 0; i < newSize8; i++) {
            System.out.print(arrayA8[i] + (i < newSize8 - 1 ? ", " : ""));
        }
        System.out.println("], новый размер: " + newSize8);
        
        System.out.println("\nВариант 9: Сортировка");
        double[] arrayA9 = Arrays.copyOf(arrayA, arrayA.length);
        printArray(arrayA9, "До сортировки");
        sortArray(arrayA9);
        printArray(arrayA9, "После сортировки");
        
        System.out.println("\nВариант 10: Индексный массив");
        double[] arrayA10 = Arrays.copyOf(arrayA, arrayA.length);
        printArray(arrayA10, "Исходный массив");
        int[] indexArray = createIndexArray(arrayA10);
        printArray(indexArray, "Индексный массив");
        
        System.out.println("\nВариант 11: Преобразование в 'колокол'");
        double[] arrayA11 = Arrays.copyOf(arrayA, arrayA.length);
        printArray(arrayA11, "До преобразования");
        arrangeLikeBell(arrayA11);
        printArray(arrayA11, "После преобразования");
        
        System.out.println("\nВариант 12: Разделение по индексам");
        double[] arrayA12 = Arrays.copyOf(arrayA, arrayA.length);
        double[] arrayB12 = new double[(arrayA12.length + 1) / 2];
        double[] arrayC12 = new double[arrayA12.length / 2];
        splitByIndex(arrayA12, arrayB12, arrayC12);
        printArray(arrayA12, "Исходный массив A");
        printArray(arrayB12, "Массив B (нечетные индексы)");
        printArray(arrayC12, "Массив C (четные индексы)");
        
        System.out.println("\nВариант 13: Разделение по четности");
        int[] arrayA13 = Arrays.copyOf(intArrayA, intArrayA.length);
        int[] arrayB13 = new int[arrayA13.length];
        int[] arrayC13 = new int[arrayA13.length];
        splitByParity(arrayA13, arrayB13, arrayC13);
        printArray(arrayA13, "Исходный массив A");
        printArray(arrayB13, "Массив B (четные числа)");
        printArray(arrayC13, "Массив C (нечетные числа)");
    }
}