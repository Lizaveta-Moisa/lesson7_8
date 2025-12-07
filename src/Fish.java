class Fish extends Animal implements Swimmable, Moveable {
    public Fish(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Blub");
    }

    @Override
    public void move() {
        System.out.println(name + " is swimming");
    }

    @Override
    public void swim() {
        System.out.println(name + " is swimming fast");
    }
}
