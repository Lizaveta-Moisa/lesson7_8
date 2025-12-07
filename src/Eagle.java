class Eagle extends Animal implements Flyable, Moveable {
    public Eagle(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Screech");
    }

    @Override
    public void move() {
        System.out.println(name + " is soaring");
    }

    @Override
    public void fly() {
        System.out.println(name + " is flying high");
    }
}
