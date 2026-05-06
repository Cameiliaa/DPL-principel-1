// ============================================
// 1. CLASS & OBJECT
// ============================================
// Blueprint for creating objects
class Animal {
    // Fields (attributes/properties)
    String name;
    int age;
    
    // Constructor - special method to create objects
    Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Method (behavior)
    void eat() {
        System.out.println(name + " is eating...");
    }
}

// ============================================
// 2. ENCAPSULATION
// ============================================
// Hiding data and providing controlled access
class Pet {
    // Private fields - can't be accessed directly from outside
    private String name;
    private int age;
    private double weight;
    
    // Constructor
    public Pet(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }
    
    // Getter methods - controlled reading
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    // Setter methods - controlled writing with validation
    public void setAge(int age) {
        if (age > 0 && age < 50) {
            this.age = age;
        } else {
            System.out.println("Invalid age!");
        }
    }
    
    public void setWeight(double weight) {
        if (weight > 0) {
            this.weight = weight;
        }
    }
}

// ============================================
// 3. INHERITANCE
// ============================================
// Parent class (Superclass/Base class)
class AnimalBase {
    protected String name;
    protected int age;
    
    public AnimalBase(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void eat() {
        System.out.println(name + " is eating...");
    }
    
    public void sleep() {
        System.out.println(name + " is sleeping...");
    }
}

// Child class (Subclass/Derived class) - inherits from AnimalBase
class Dog extends AnimalBase {
    private String breed;
    
    public Dog(String name, int age, String breed) {
        super(name, age); // Call parent constructor
        this.breed = breed;
    }
    
    // Dog-specific method
    public void bark() {
        System.out.println(name + " says: Woof! Woof!");
    }
    
    public String getBreed() {
        return breed;
    }
}

class Cat extends AnimalBase {
    private boolean isIndoor;
    
    public Cat(String name, int age, boolean isIndoor) {
        super(name, age);
        this.isIndoor = isIndoor;
    }
    
    // Cat-specific method
    public void meow() {
        System.out.println(name + " says: Meow!");
    }
}

// ============================================
// 4. POLYMORPHISM
// ============================================
// a) Method Overriding (Runtime Polymorphism)
class Bird extends AnimalBase {
    public Bird(String name, int age) {
        super(name, age);
    }
    
    // Override parent method - same signature, different implementation
    @Override
    public void eat() {
        System.out.println(name + " is pecking seeds...");
    }
    
    public void fly() {
        System.out.println(name + " is flying high!");
    }
}

// b) Method Overloading (Compile-time Polymorphism)
class Calculator {
    // Same method name, different parameters
    public int add(int a, int b) {
        return a + b;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

// ============================================
// 5. ABSTRACTION
// ============================================
// Abstract class - can't be instantiated directly
abstract class Payment {
    protected double amount;
    
    public Payment(double amount) {
        this.amount = amount;
    }
    
    // Abstract method - must be implemented by child classes
    public abstract void processPayment();
    
    // Concrete method - can be used as is
    public void printReceipt() {
        System.out.println("Receipt: Payment of $" + amount + " processed.");
    }
}

class CashPayment extends Payment {
    public CashPayment(double amount) {
        super(amount);
    }
    
    @Override
    public void processPayment() {
        System.out.println("Processing cash payment of $" + amount);
    }
}

class CardPayment extends Payment {
    private String cardNumber;
    
    public CardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }
    
    @Override
    public void processPayment() {
        System.out.println("Processing card payment of $" + amount + 
                         " from card ending in " + cardNumber.substring(cardNumber.length() - 4));
    }
}

// ============================================
// 6. INTERFACE
// ============================================
// Interface - 100% abstraction, multiple interfaces can be implemented
interface Trainable {
    void train(String trick); // public abstract by default
    boolean canPerformTrick(String trick);
}

interface Grooming {
    void groom();
}

// A class can implement multiple interfaces
class TrainedDog extends Dog implements Trainable, Grooming {
    private String knownTrick;
    
    public TrainedDog(String name, int age, String breed) {
        super(name, age, breed);
        this.knownTrick = "";
    }
    
    @Override
    public void train(String trick) {
        this.knownTrick = trick;
        System.out.println(name + " learned: " + trick);
    }
    
    @Override
    public boolean canPerformTrick(String trick) {
        return this.knownTrick.equals(trick);
    }
    
    @Override
    public void groom() {
        System.out.println(name + " is getting a haircut and bath!");
    }
}

// ============================================
// MAIN CLASS - Testing Everything
// ============================================
public class OOPDemo {
    public static void main(String[] args) {
        System.out.println("=== OOP CONCEPTS DEMONSTRATION ===\n");
        
        // 1. CLASS & OBJECT
        System.out.println("1. CLASS & OBJECT:");
        Animal animal1 = new Animal("Generic Animal", 5);
        animal1.eat();
        System.out.println();
        
        // 2. ENCAPSULATION
        System.out.println("2. ENCAPSULATION:");
        Pet myPet = new Pet("Fluffy", 3, 5.5);
        System.out.println("Pet name: " + myPet.getName());
        myPet.setAge(4); // Valid
        myPet.setAge(100); // Invalid - controlled by setter
        System.out.println();
        
        // 3. INHERITANCE
        System.out.println("3. INHERITANCE:");
        Dog myDog = new Dog("Buddy", 2, "Golden Retriever");
        myDog.eat(); // Inherited from AnimalBase
        myDog.sleep(); // Inherited from AnimalBase
        myDog.bark(); // Dog's own method
        System.out.println("Breed: " + myDog.getBreed());
        System.out.println();
        
        Cat myCat = new Cat("Whiskers", 3, true);
        myCat.eat(); // Inherited
        myCat.meow(); // Cat's own method
        System.out.println();
        
        // 4. POLYMORPHISM
        System.out.println("4. POLYMORPHISM:");
        
        // a) Method Overriding (Runtime Polymorphism)
        System.out.println("   a) Method Overriding:");
        AnimalBase polymorphicAnimal;
        
        polymorphicAnimal = new Dog("Max", 4, "Labrador");
        polymorphicAnimal.eat(); // Calls AnimalBase's eat()
        
        polymorphicAnimal = new Bird("Tweety", 1);
        polymorphicAnimal.eat(); // Calls Bird's overridden eat()
        
        // b) Method Overloading (Compile-time Polymorphism)
        System.out.println("\n   b) Method Overloading:");
        Calculator calc = new Calculator();
        System.out.println("2 + 3 = " + calc.add(2, 3));
        System.out.println("2.5 + 3.7 = " + calc.add(2.5, 3.7));
        System.out.println("1 + 2 + 3 = " + calc.add(1, 2, 3));
        System.out.println();
        
        // 5. ABSTRACTION
        System.out.println("5. ABSTRACTION:");
        Payment cashPayment = new CashPayment(50.0);
        cashPayment.processPayment();
        cashPayment.printReceipt();
        
        Payment cardPayment = new CardPayment(75.0, "1234567890123456");
        cardPayment.processPayment();
        cardPayment.printReceipt();
        System.out.println();
        
        // 6. INTERFACE
        System.out.println("6. INTERFACE:");
        TrainedDog smartDog = new TrainedDog("Charlie", 3, "Border Collie");
        smartDog.train("sit");
        smartDog.train("fetch");
        System.out.println("Can fetch? " + smartDog.canPerformTrick("fetch"));
        System.out.println("Can roll over? " + smartDog.canPerformTrick("roll over"));
        smartDog.groom();
        smartDog.bark(); // Still has Dog methods
    }
}