public class Main {
    public static void main(String[] args) {
        // instantiate objects
        Animal animal = new Animal("mickey", 5);
        Dog dog = new Dog("rex", 3, "golden retriever");
        Cat cat = new Cat("whiskers", 2, true);

        // call methods and print details
        animal.makeSound();
        System.out.println(animal.getName() + " is " + animal.getAge() + " years old.");

        dog.makeSound();
        System.out.println(dog.getName() + " is a " + dog.getBreed() + " and is " + dog.getAge() + " years old.");
        cat.makeSound();
        System.out.println(cat.getName() + " is " + (cat.getIsIndoor() ? "an indoor cat" : "an outdoor cat")
                + " and is " + cat.getAge() + " years old.");
    }
}