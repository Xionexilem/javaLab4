package task;

import java.util.List;
import java.util.function.BinaryOperator;

public class Reduction {
    public static <T> T reduce(List<T> list, T identity, BinaryOperator<T> accumulator) {
        T result = identity;
        if (list == null || list.isEmpty()) return result;
        for (T item : list) {
            result = accumulator.apply(result, item);
        }
        return result;
    }
}
