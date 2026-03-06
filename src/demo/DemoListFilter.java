package demo;

import java.util.Arrays;
import java.util.List;

import task.ListFilter;

public class DemoListFilter extends Demo {
    public static void demo() {
	List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        System.out.println("Исходные строки: " + strings);
        
        List<String> filteredStrings = ListFilter.filter(strings, s -> s.length() >= 3);
        System.out.println("Строки длиной >= 3 символов: " + filteredStrings);
        
        System.out.println();
        
        List<Integer> numbers = Arrays.asList(1, -3, 7);
        System.out.println("Исходные числа: " + numbers);
        
        List<Integer> filteredNumbers = ListFilter.filter(numbers, n -> n <= 0);
        System.out.println("Неположительные числа: " + filteredNumbers);
        
        System.out.println();
        
        List<int[]> arrays = Arrays.asList(
            new int[]{-1, -2, -3},
            new int[]{-1, 2, -3},
            new int[]{0, -2, -5}
        );
        
        System.out.println("Исходные массивы:");
        for (int[] arr : arrays) {
            System.out.println(Arrays.toString(arr));
        }
        
        List<int[]> filteredArrays = ListFilter.filter(arrays, arr -> {
            for (int num : arr) {
                if (num > 0) {
                    return false; 
                }
            }
            return true; 
        });
        
        System.out.println("Массивы без положительных элементов:");
        for (int[] arr : filteredArrays) {
            System.out.println(Arrays.toString(arr));
        }
    }
}
