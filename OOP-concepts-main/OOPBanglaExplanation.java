// ============================================
// Simple examples to understand POLYMORPHISM
// ============================================

// 1. METHOD OVERLOADING (Compile-time Polymorphism)
// Same name, different parameters
class Calculator {
    // Same method name "add" but different parameters
    
    public int add(int a, int b) {
        System.out.println("Adding two integers");
        return a + b;
    }
    
    public double add(double a, double b) {
        System.out.println("Adding two doubles");
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        System.out.println("Adding three integers");
        return a + b + c;
    }
    
    public String add(String a, String b) {
        System.out.println("Concatenating two strings");
        return a + b;
    }
}

// 2. METHOD OVERRIDING (Runtime Polymorphism)
// Child class writes parent's method in its own way

// Parent class
class Animal {
    public void makeSound() {
        System.out.println("Making some sound");
    }
    
    public void eat() {
        System.out.println("Eating...");
    }
}

// Child class - Dog
class Dog extends Animal {
    // Overriding parent's makeSound()
    @Override
    public void makeSound() {
        System.out.println("Woof woof!");
    }
    
    // Overriding eat()
    @Override
    public void eat() {
        System.out.println("Dog is eating bone");
    }
}

// Child class - Cat
class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Meow meow!");
    }
    
    @Override
    public void eat() {
        System.out.println("Cat is drinking milk");
    }
}

// Child class - Cow
class Cow extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Moo moo!");
    }
    
    @Override
    public void eat() {
        System.out.println("Cow is eating grass");
    }
}

// ============================================
// Complete OOP CONCEPTS - Detailed Explanation
// ============================================

// 1. CLASS AND OBJECT
// Class = Blueprint
// Object = Real thing

class Mobile {
    // Properties/Attributes
    String brand;
    String model;
    int price;
    int batteryPercent;
    
    // Constructor - Runs when object is created
    Mobile(String brand, String model, int price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.batteryPercent = 100;
        System.out.println(brand + " " + model + " mobile created!");
    }
    
    // Methods/Behaviors
    void call(String number) {
        System.out.println("Calling " + number + "...");
        batteryPercent -= 5;
    }
    
    void charge() {
        System.out.println("Charging...");
        batteryPercent = 100;
    }
    
    void showBattery() {
        System.out.println("Battery: " + batteryPercent + "%");
    }
}

// 2. ENCAPSULATION (Data Hiding)
// Make private + getter/setter for control

class BankAccount {
    // Private means can't access directly from outside
    private String accountNumber;
    private String ownerName;
    private double balance;
    private String password;
    
    public BankAccount(String accountNumber, String ownerName, String password) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = 0;
        this.password = password;
    }
    
    // Getter - Read permission
    public double getBalance(String pass) {
        if (pass.equals(this.password)) {
            return balance;
        } else {
            System.out.println("Wrong password!");
            return -1;
        }
    }
    
    // Setter - Write permission (with validation)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited. New balance: " + balance);
        } else {
            System.out.println("Invalid amount!");
        }
    }
    
    public void withdraw(double amount, String pass) {
        if (!pass.equals(this.password)) {
            System.out.println("Wrong password!");
            return;
        }
        
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(amount + " withdrawn. Remaining: " + balance);
        } else {
            System.out.println("Insufficient funds or invalid amount!");
        }
    }
}

// 3. INHERITANCE (Inheritance)
// Child gets everything from Parent

class Person {
    protected String name;
    protected int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void introduce() {
        System.out.println("My name is " + name + ", age " + age);
    }
    
    public void eat() {
        System.out.println(name + " is eating");
    }
}

// Student is child of Person
class Student extends Person {
    private String studentId;
    private String department;
    
    public Student(String name, int age, String studentId, String department) {
        super(name, age); // Call parent's constructor
        this.studentId = studentId;
        this.department = department;
    }
    
    // Student's own method
    public void study() {
        System.out.println(name + " is studying (" + department + " department)");
    }
    
    @Override
    public void introduce() {
        System.out.println("I am " + name + ", age " + age + 
                         ", ID: " + studentId + ", Department: " + department);
    }
}

// Teacher is also child of Person
class Teacher extends Person {
    private String subject;
    private double salary;
    
    public Teacher(String name, int age, String subject, double salary) {
        super(name, age);
        this.subject = subject;
        this.salary = salary;
    }
    
    public void teach() {
        System.out.println(name + " is teaching " + subject);
    }
    
    @Override
    public void introduce() {
        System.out.println("I am " + name + ", " + subject + " teacher");
    }
}

// 4. ABSTRACTION
// Show only important things, hide details

abstract class Vehicle {
    protected String brand;
    protected int speed;
    
    public Vehicle(String brand) {
        this.brand = brand;
        this.speed = 0;
    }
    
    // Abstract method - Children must implement
    public abstract void start();
    public abstract void stop();
    
    // Normal method - Everyone can use
    public void accelerate(int increase) {
        speed += increase;
        System.out.println(brand + " speed is now " + speed + " km/h");
    }
}

class Car extends Vehicle {
    public Car(String brand) {
        super(brand);
    }
    
    @Override
    public void start() {
        System.out.println(brand + " car started - engine on!");
    }
    
    @Override
    public void stop() {
        speed = 0;
        System.out.println(brand + " car stopped - brake!");
    }
}

class Bike extends Vehicle {
    public Bike(String brand) {
        super(brand);
    }
    
    @Override
    public void start() {
        System.out.println(brand + " bike started - kick start!");
    }
    
    @Override
    public void stop() {
        speed = 0;
        System.out.println(brand + " bike stopped!");
    }
}

// 5. INTERFACE
// Empty blueprint, must implement

interface Chargeable {
    void charge();
    void showBatteryStatus();
}

interface Connectable {
    void connectToWifi(String wifiName);
    void disconnect();
}

// One class can implement multiple interfaces
class Smartphone implements Chargeable, Connectable {
    private String name;
    private int battery;
    private boolean isConnected;
    
    public Smartphone(String name) {
        this.name = name;
        this.battery = 50;
        this.isConnected = false;
    }
    
    @Override
    public void charge() {
        battery = 100;
        System.out.println(name + " is fully charged!");
    }
    
    @Override
    public void showBatteryStatus() {
        System.out.println(name + " battery: " + battery + "%");
    }
    
    @Override
    public void connectToWifi(String wifiName) {
        isConnected = true;
        System.out.println(name + " connected to " + wifiName);
    }
    
    @Override
    public void disconnect() {
        isConnected = false;
        System.out.println(name + " disconnected");
    }
}

// ============================================
// MAIN - Testing everything
// ============================================
public class OOPBanglaExplanation {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   OOP CONCEPTS - Detailed Explanation  ║");
        System.out.println("╔════════════════════════════════════════╗\n");
        
        // ========== METHOD OVERLOADING ==========
        System.out.println("━━━━━ 1. METHOD OVERLOADING (Compile-time Polymorphism) ━━━━━");
        System.out.println("Same method name, different parameters\n");
        
        Calculator calc = new Calculator();
        System.out.println("Result: " + calc.add(5, 10));
        System.out.println("Result: " + calc.add(5.5, 10.5));
        System.out.println("Result: " + calc.add(1, 2, 3));
        System.out.println("Result: " + calc.add("Hello", "World"));
        
        System.out.println("\n💡 Got it? Same 'add' method but different work based on parameters!\n");
        
        // ========== METHOD OVERRIDING ==========
        System.out.println("━━━━━ 2. METHOD OVERRIDING (Runtime Polymorphism) ━━━━━");
        System.out.println("Child changes parent's method\n");
        
        // This is the fun of Polymorphism!
        // Controlling different objects with same type variable (Animal)
        Animal animal1 = new Dog();
        Animal animal2 = new Cat();
        Animal animal3 = new Cow();
        
        System.out.println("Runtime decides which method runs:");
        animal1.makeSound(); // Dog's method
        animal1.eat();
        
        animal2.makeSound(); // Cat's method
        animal2.eat();
        
        animal3.makeSound(); // Cow's method
        animal3.eat();
        
        System.out.println("\n💡 See! animal1, animal2, animal3 are all Animal type but");
        System.out.println("   runtime calls their own class methods!\n");
        
        // ========== CLASS & OBJECT ==========
        System.out.println("━━━━━ 3. CLASS AND OBJECT ━━━━━");
        System.out.println("Class = Blueprint, Object = Real thing\n");
        
        Mobile mobile1 = new Mobile("Samsung", "Galaxy S23", 85000);
        Mobile mobile2 = new Mobile("iPhone", "15 Pro", 150000);
        
        mobile1.showBattery();
        mobile1.call("01711223344");
        mobile1.showBattery();
        mobile1.charge();
        mobile1.showBattery();
        
        System.out.println("\n💡 Two different objects from same Mobile class!\n");
        
        // ========== ENCAPSULATION ==========
        System.out.println("━━━━━ 4. ENCAPSULATION (Data Hiding) ━━━━━");
        System.out.println("Private field + Getter/Setter = Control\n");
        
        BankAccount account = new BankAccount("123456", "Rahim", "secret123");
        account.deposit(5000);
        account.deposit(-100); // Invalid amount, won't deposit
        
        System.out.println("Check balance: " + account.getBalance("secret123"));
        System.out.println("Check with wrong pass: " + account.getBalance("wrong"));
        
        account.withdraw(2000, "secret123");
        account.withdraw(5000, "secret123"); // Not enough money
        
        System.out.println("\n💡 Private prevents direct balance change!");
        System.out.println("   Control through methods\n");
        
        // ========== INHERITANCE ==========
        System.out.println("━━━━━ 5. INHERITANCE (Inheritance) ━━━━━");
        System.out.println("Child gets everything from Parent\n");
        
        Student student = new Student("Karim", 20, "CS-101", "Computer Science");
        Teacher teacher = new Teacher("Ali Sir", 45, "Physics", 50000);
        
        student.introduce(); // Person + Student info
        student.eat(); // From Person
        student.study(); // Own method
        
        System.out.println();
        
        teacher.introduce();
        teacher.eat(); // From Person
        teacher.teach(); // Own method
        
        System.out.println("\n💡 Student and Teacher both inherit from Person!");
        System.out.println("   They get eat(), introduce()\n");
        
        // ========== ABSTRACTION ==========
        System.out.println("━━━━━ 6. ABSTRACTION ━━━━━");
        System.out.println("Show only important things, hide details\n");
        
        Vehicle car = new Car("Toyota");
        Vehicle bike = new Bike("Yamaha");
        
        car.start();
        car.accelerate(60);
        car.accelerate(40);
        car.stop();
        
        System.out.println();
        
        bike.start();
        bike.accelerate(50);
        bike.stop();
        
        System.out.println("\n💡 Vehicle abstract class - can't create direct object");
        System.out.println("   But can create Car, Bike that extend Vehicle\n");
        
        // ========== INTERFACE ==========
        System.out.println("━━━━━ 7. INTERFACE ━━━━━");
        System.out.println("Empty blueprint, must implement\n");
        
        Smartphone phone = new Smartphone("Galaxy A54");
        phone.showBatteryStatus();
        phone.charge();
        phone.showBatteryStatus();
        phone.connectToWifi("MyHome-WiFi");
        phone.disconnect();
        
        System.out.println("\n💡 Smartphone implements two interfaces!");
        System.out.println("   One class can implement multiple interfaces\n");
        
        // ========== Summary ==========
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    Summary                                 ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ 1. Overloading  = Same name, diff params (Compile)         ║");
        System.out.println("║ 2. Overriding   = Change parent method (Runtime)           ║");
        System.out.println("║ 3. Class/Object = Blueprint/Real thing                     ║");
        System.out.println("║ 4. Encapsulation= Data hiding + Control                    ║");
        System.out.println("║ 5. Inheritance  = Get everything from Parent               ║");
        System.out.println("║ 6. Abstraction  = Show important, hide details             ║");
        System.out.println("║ 7. Interface    = Empty blueprint, implement               ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}