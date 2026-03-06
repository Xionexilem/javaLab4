package demo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import task.Collecting;

public class DemoCollecting extends Demo {
    public static void demo() {
	List<Integer> nums = List.of(1, -3, 7);
        Map<String, List<Integer>> posNeg = Collecting.collectTo(
            nums,
            HashMap::new,
            (map, v) -> {
                map.computeIfAbsent(v >= 0 ? "positive" : "negative", k -> new ArrayList<>()).add(v);
            }
        );
        System.out.println("1) Положительные/Отрицательные: " + posNeg);

        List<String> strs = List.of("qwerty", "asdfg", "zx", "qw");
        Map<Integer, List<String>> byLength = Collecting.collectTo(
            strs,
            HashMap::new,
            (map, s) -> map.computeIfAbsent(s.length(), k -> new ArrayList<>()).add(s)
        );
        System.out.println("2) По длине: " + byLength);

        List<String> strsWithDup = List.of("qwerty", "asdfg", "qwerty", "qw");
        Set<String> unique = Collecting.collectTo(
            strsWithDup,
            HashSet::new,
            Set::add
        );
        System.out.println("3) Уникальные: " + unique);
    }
	
}
