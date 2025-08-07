/**
 * The Dog class implements the Animal interface.
 * This means it MUST provide implementations for ALL methods in Animal.
 */
public class Dog implements Animal {
    
    // Attributes specific to Dogs
    private String name;
    private String breed;
    private double weight;
    private int age;
    private String color;
    
    // Constructor - this runs when we create a new Rabbit
    public Dog(String name, String breed, double weight, int age, String color) {
        this.name = name;
        this.breed = breed;
        this.weight = weight
        this.age = age;
        this.color = color;
    }
    
    // Implementation of eat() from Animal interface
    @Override
    public void eat() {
        System.out.println("Dog eats Kibble");
    }
    
    // Implementation of sleep() from Animal interface
    @Override
    public void sleep() {
        System.out.println("The dog turns over before going to sleep");
    }
    
    // Implementation of makeSound() from Animal interface
    @Override
    public void makeSound() {
        System.out.println("The dogs bark");
    }
    
    // Implementation of move() from Animal interface
    @Override
    public void move() {
        System.out.println("Dogs can run very fast");
    }
    
    // Implementation of getSpecies() from Animal interface
    @Override
    public String getSpecies() {
        return "Dog";
    }
    
    // Methods unique to Dog (not from the interface)
    public void bite() {
        System.out.println("The Dog bites different things");
    }
    
    public void wiggleEars() {
        System.out.println("The rabbit wiggles its " + earLength + " cm long ears");
    }
    
    // Getter methods for attributes
    public String getFurColor() {
        return furColor;
    }
    
    public double getEarLength() {
        return earLength;
    }
}
