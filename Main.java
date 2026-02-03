public class Main {
    public static void main(String[] args) {
        Animal[] animals = new Animal[]{new Dog(), new Cat(), new Dog()};
        for (Animal animal : animals) {
            animal.speak();
        }

        A a = new B();
        a.process("hi");

        for (Animal aAnimal : animals) {
            if (aAnimal instanceof Dog) {
                ((Dog) aAnimal).fetchSteak();
            }
        }
    }
}
