public class Task_1 {
    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.catchMouse();
        cat.giveVoice();

        Dog dog = new Dog();
        dog.bringStick();
        dog.play();

        Hamster hamster = new Hamster();
        hamster.hideFood();
        hamster.sleep();

        Fish fish = new Fish();
        fish.sleep();

        Spider spider = new Spider();
        System.out.println("У паука " + spider.getPawsCount() + " лапок.");
    }
}

abstract class Pet {
    protected final short pawsCount;
    private final String voice;

    public Pet (short pawsCount, String voice) {
        this.pawsCount = pawsCount;
        this.voice = voice;
    }

    public void sleep() {
        System.out.println("Сплю");
    }

    public void play() {
        System.out.println("Играю");
    }

    public void giveVoice() {
        System.out.println(voice);
    }
}

class Fish extends Pet {

    public Fish() {
        super((short) 0, "Молчит");
    }
}

class Spider extends Pet {

    public Spider() {
        super((short) 8, "Молчит и смотрит");
    }

    public short getPawsCount() {
        return super.pawsCount;
    }
}

class Dog extends Pet {

    public Dog() {
        super((short) 4, "Лает");
    }

    public void bringStick() {
        System.out.println("Принёс палочку, как хороший мальчик!");
    }
}

class Cat extends Pet {

    public Cat() {
        super((short) 4, "Мяучит");
    }

    public void catchMouse() {
        System.out.println("Поймала мышку!");
    }
}

class Hamster extends Pet {

    public Hamster() {
        super((short) 4, "Фырчит");
    }

    public void hideFood() {
        System.out.println("Вся еда — в щёчках!");
    }
}
