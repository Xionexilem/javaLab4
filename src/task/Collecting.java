package task;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class Collecting {
    public static <T, P> P collectTo(List<T> source,
                                     Supplier<P> collectionFactory,
                                     BiConsumer<P, T> accumulator) {
        P result = collectionFactory.get();
        for (T t : source) {
            accumulator.accept(result, t);
        }
        return result;
    }	
}
