package demo;

import java.util.Arrays;
import java.util.List;

import task.Map;

public class DemoMap extends Demo {
    public static void demo() {
	List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        List<Integer> lengths = Map.map(strings, s -> s.length());
        System.out.println("Длины строк: " + lengths);
        
        List<Integer> numbers = Arrays.asList(1, -3, 7);
        List<Integer> absoluteNumbers = Map.map(numbers, n -> Math.abs(n));
        System.out.println("Абсолютные значения: " + absoluteNumbers);
        
        List<int[]> arrays = Arrays.asList(
            new int[]{1, 2, 3},
            new int[]{-5, 0, 5},
            new int[]{10, 20, 30, 5}
        );
        List<Integer> maxValues = Map.map(arrays, arr -> {
            int max = arr[0];
            for (int num : arr) {
                if (num > max) {
                    max = num;
                }
            }
            return max;
        });
        System.out.println("Максимальные значения массивов: " + maxValues);
    }
}
