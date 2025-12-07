class Duck extends Animal implements Flyable, Swimmable, Moveable {
    public Duck(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Quack");
    }

    @Override
    public void move() {
        System.out.println(name + " is walking");
    }

    @Override
    public void fly() {
        System.out.println(name + " is flying");
    }

    @Override
    public void swim() {
        System.out.println(name + " is swimming");
    }
}
