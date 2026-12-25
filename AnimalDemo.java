interface Animal {
    void makeSound();
    void eat();
}

class Dog implements Animal {
    public void makeSound() { System.out.println("Dog: Woof!"); }
    public void eat() { System.out.println("The dog eats kibble."); }
}

class Cat implements Animal {
    public void makeSound() { System.out.println("Cat: Meow!"); }
    public void eat() { System.out.println("The cat eats fish."); }
}

public class AnimalDemo {
    public static void main(String[] args) {
        Animal[] animals = {new Dog(), new Cat()};
        for (Animal animal : animals) {
            animal.makeSound();
            animal.eat();
        }
    }
}
