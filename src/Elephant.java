class Elephant extends Animal implements Moveable {
    public Elephant(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Trumpet");
    }

    @Override
    public void move() {
        System.out.println(name + " is walking slowly");
    }
}


