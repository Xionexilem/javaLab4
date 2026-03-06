package task;

import java.util.Set;

public class MaxBox {
    public static Number maxValNumber(Set<Box<Number>> boxes) {
        if (boxes.isEmpty()) {
            throw new IllegalArgumentException("Набор коробок не может быть пустым");
        }

        Number maxValue = null;

        for (Box<Number> box : boxes) {
            Number stored = box.getStored();
            if (stored != null) {
                if (maxValue == null || maxValue.doubleValue() < stored.doubleValue()) {
                    maxValue = stored;
                }
            }
        }

        return maxValue;
    }
}

