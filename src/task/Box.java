package task;

public class Box<T> {
    T stored = null;

    public T getStored() {
        T returns = stored;
        stored = null;
        return returns;
    }

    public void setStored(T stored) {
        if (!isFilled()) {
           this.stored = stored;
        } else {
            throw new IllegalArgumentException("Коробка заполнена!");
        }
    }

    public boolean isFilled() {
        return stored != null;
    }
}
