package Lab06;
class Animal {
    public void sound() {
        System.out.println("Some animal sound");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Dog says: Woof!");
    }
}

class Cat extends Animal {
    @Override
    public void sound() {
        System.out.println("Cat says: Meow!");
    }
}
public class AnimalTest {
    static void main(String[] args) {
        Animal A1= new Dog();
        Animal A2= new Cat();
        A1.sound();
        A2.sound();
    }
}
