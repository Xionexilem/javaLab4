package demo;

import task.Box;

public class DemoBox extends Demo { 
    public static void demo() {
	Box<Integer> box = new Box<>();

	box.setStored(3);
	System.out.println("Положено в коробку число: 3");
	System.out.println("В коробке что-то находится?: " + box.isFilled());

	System.out.println("Коробка: " + box);

	int valueBox = box.getStored();
	System.out.println("В коробке хранилось: " + valueBox);
	System.out.println("В коробке что-то находится?: " + box.isFilled());
    }

}
