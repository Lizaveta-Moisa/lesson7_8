class Bird extends Animal implements Flyable, Moveable {
   public Bird(String name, int age) {
        super(name, age);
   }
    @Override
    public void makeSound() {
        System.out.println("Chirp");
    }

    @Override
    public void move() {
        System.out.println(name + " is walking");
    }

    @Override
    public void fly() {
        System.out.println(name + " is flying");
    }
}
