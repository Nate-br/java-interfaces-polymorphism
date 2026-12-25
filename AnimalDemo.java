interface Animal {
    void makeSound();
    void eat();
}

class Dog implements Animal {
    public void makeSound() {
        System.out.println("Dog: Woof!");
    }

    public void eat() {
        System.out.println("The dog eats kibble.");
    }
}

class Cat implements Animal {
    public void makeSound() {
        System.out.println("Cat: Meow!");
    }

    public void eat() {
        System.out.println("The cat eats fish.");
    }
}

public class AnimalDemo {
    public static void main(String args[]) {
        Dog d = new Dog();
        Cat c = new Cat();

        d.makeSound();
        d.eat();
        c.makeSound();
        c.eat();
    }
}
