package demo;

import java.util.Set;

import task.Box;
import task.MaxBox;

public class DemoMaxBox extends Demo {
    public static void printPut(Integer number, Number value) {
	System.out.println("Кладём в коробку #" + number + " значение: " + value);
    }

    public static void demo() {
	Integer value1 = 1;
	Double value2 = 2.12;
	Float value3 = 0.1f;

	printPut(1, value1);
	Box<Number> box1 = new Box<>();
	box1.setStored(value1);

	printPut(2, value2);
	Box<Number> box2 = new Box<>();
	box2.setStored(value2);

	printPut(3, value3);
	Box<Number> box3 = new Box<>();
	box3.setStored(value3);

	Set<Box<Number>> boxes = Set.of(box1, box2, box3);

	Number maxValue = MaxBox.maxValNumber(boxes);
	System.out.println("Максимально число среди хранимых в коробках: " + maxValue);
    }
	
}
