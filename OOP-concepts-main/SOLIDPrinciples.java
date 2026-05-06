// ============================================
// SOLID PRINCIPLES - Detailed Explanation
// ============================================

// ╔═══════════════════════════════════════════════════════════╗
// ║  S - Single Responsibility Principle (SRP)               ║
// ║  One class should have one responsibility                ║
// ╚═══════════════════════════════════════════════════════════╝

// ❌ Bad Example - One class doing many things
class EmployeeBad {
    String name;
    double salary;
    
    // Calculate employee salary
    public double calculateSalary() {
        return salary * 1.1;
    }
    
    // Save to database - different responsibility
    public void saveToDatabase() {
        System.out.println("Saving to database...");
    }
    
    // Send email - different responsibility
    public void sendEmail() {
        System.out.println("Sending email...");
    }
    
    // Generate report - different responsibility
    public void generateReport() {
        System.out.println("Generating report...");
    }
}

// ✅ Good Example - Each class has one responsibility
class Employee {
    String name;
    double salary;
    
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    public double calculateSalary() {
        return salary * 1.1;
    }
    
    public String getName() { return name; }
    public double getSalary() { return salary; }
}

// Separate class for database operations
class EmployeeRepository {
    public void save(Employee employee) {
        System.out.println("✓ Saved " + employee.getName() + " to database");
    }
}

// Separate class for email operations
class EmailService {
    public void sendEmail(Employee employee) {
        System.out.println("✓ Sent email to " + employee.getName());
    }
}

// Separate class for report generation
class ReportGenerator {
    public void generateReport(Employee employee) {
        System.out.println("✓ Generated report for " + employee.getName());
    }
}

// ╔═══════════════════════════════════════════════════════════╗
// ║  O - Open/Closed Principle (OCP)                         ║
// ║  Open for extension, closed for modification            ║
// ╚═══════════════════════════════════════════════════════════╝

// ❌ Bad Example - Need to modify to add new shape
class AreaCalculatorBad {
    public double calculateArea(Object shape, String type) {
        if (type.equals("circle")) {
            Circle c = (Circle) shape;
            return 3.14 * c.radius * c.radius;
        } else if (type.equals("rectangle")) {
            Rectangle r = (Rectangle) shape;
            return r.length * r.width;
        }
        // Need to add if-else for new shapes! ❌
        return 0;
    }
}

// ✅ Good Example - Easy to add new shapes
interface Shape {
    double calculateArea();
}

class Circle implements Shape {
    double radius;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    @Override
    public double calculateArea() {
        return 3.14 * radius * radius;
    }
}

class Rectangle implements Shape {
    double length;
    double width;
    
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    
    @Override
    public double calculateArea() {
        return length * width;
    }
}

// New shape - no modification of old code needed! ✅
class Triangle implements Shape {
    double base;
    double height;
    
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    
    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}

class AreaCalculator {
    public double calculateArea(Shape shape) {
        return shape.calculateArea(); // No if-else needed!
    }
}

// ╔═══════════════════════════════════════════════════════════╗
// ║  L - Liskov Substitution Principle (LSP)                 ║
// ║  Child class should replace parent class                 ║
// ╚═══════════════════════════════════════════════════════════╝

// ❌ Bad Example - Not all birds can fly
class Bird {
    public void fly() {
        System.out.println("Flying...");
    }
}

class Sparrow extends Bird {
    // OK - sparrow can fly
}

class Ostrich extends Bird {
    @Override
    public void fly() {
        throw new UnsupportedOperationException("Ostrich cannot fly!"); // ❌ Problem!
    }
}

// ✅ Good Example - Proper abstraction
interface BirdInterface {
    void eat();
    void move();
}

interface Flyable {
    void fly();
}

class SparrowGood implements BirdInterface, Flyable {
    @Override
    public void eat() {
        System.out.println("Sparrow is eating");
    }
    
    @Override
    public void move() {
        fly(); // Sparrow flies
    }
    
    @Override
    public void fly() {
        System.out.println("Sparrow is flying");
    }
}

class OstrichGood implements BirdInterface {
    @Override
    public void eat() {
        System.out.println("Ostrich is eating");
    }
    
    @Override
    public void move() {
        System.out.println("Ostrich is running"); // Runs, doesn't fly
    }
}

// ╔═══════════════════════════════════════════════════════════╗
// ║  I - Interface Segregation Principle (ISP)               ║
// ║  Break large interfaces into smaller ones               ║
// ╚═══════════════════════════════════════════════════════════╝

// ❌ Bad Example - One big interface, must implement everything
interface WorkerBad {
    void work();
    void eat();
    void sleep();
    void getSalary();
}

class HumanWorker implements WorkerBad {
    public void work() { System.out.println("Working"); }
    public void eat() { System.out.println("Eating"); }
    public void sleep() { System.out.println("Sleeping"); }
    public void getSalary() { System.out.println("Got salary"); }
}

class RobotWorker implements WorkerBad {
    public void work() { System.out.println("Robot working"); }
    public void eat() { } // Robot doesn't eat! But must implement ❌
    public void sleep() { } // Robot doesn't sleep! ❌
    public void getSalary() { } // Robot doesn't get salary! ❌
}

// ✅ Good Example - Small interfaces
interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

interface Sleepable {
    void sleep();
}

interface Payable {
    void getSalary();
}

// Human implements all interfaces
class HumanWorkerGood implements Workable, Eatable, Sleepable, Payable {
    public void work() { System.out.println("Human is working"); }
    public void eat() { System.out.println("Human is eating"); }
    public void sleep() { System.out.println("Human is sleeping"); }
    public void getSalary() { System.out.println("Human got salary"); }
}

// Robot implements only needed interfaces
class RobotWorkerGood implements Workable {
    public void work() { System.out.println("Robot is working"); }
    // No need to implement unnecessary methods! ✅
}

// ╔═══════════════════════════════════════════════════════════╗
// ║  D - Dependency Inversion Principle (DIP)                ║
// ║  High-level modules shouldn't depend on low-level       ║
// ╚═══════════════════════════════════════════════════════════╝

// ❌ Bad Example - Directly depends on concrete class
class MySQLDatabase {
    public void save(String data) {
        System.out.println("Saving to MySQL: " + data);
    }
}

class UserServiceBad {
    private MySQLDatabase database; // Tightly coupled to MySQL ❌
    
    public UserServiceBad() {
        this.database = new MySQLDatabase();
    }
    
    public void saveUser(String user) {
        database.save(user);
        // To use MongoDB, need to change entire code! ❌
    }
}

// ✅ Good Example - Depends on abstraction
interface Database {
    void save(String data);
}

class MySQLDatabaseGood implements Database {
    @Override
    public void save(String data) {
        System.out.println("✓ Saved to MySQL: " + data);
    }
}

class MongoDBDatabase implements Database {
    @Override
    public void save(String data) {
        System.out.println("✓ Saved to MongoDB: " + data);
    }
}

class PostgreSQLDatabase implements Database {
    @Override
    public void save(String data) {
        System.out.println("✓ Saved to PostgreSQL: " + data);
    }
}

// High-level class - depends on interface
class UserService {
    private Database database; // Interface ✅
    
    // Constructor injection - can inject any database
    public UserService(Database database) {
        this.database = database;
    }
    
    public void saveUser(String user) {
        database.save(user);
        // Doesn't care which database is used!
    }
}

// ============================================
// MAIN CLASS - Testing all principles
// ============================================
public class SOLIDPrinciples {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║           SOLID PRINCIPLES - Detailed Explanation         ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝\n");
        
        // ========== S - Single Responsibility ==========
        System.out.println("━━━━━ S - Single Responsibility Principle ━━━━━");
        System.out.println("One class should have one responsibility\n");
        
        Employee emp = new Employee("Rahim", 50000);
        EmployeeRepository repo = new EmployeeRepository();
        EmailService emailService = new EmailService();
        ReportGenerator reportGen = new ReportGenerator();
        
        repo.save(emp);
        emailService.sendEmail(emp);
        reportGen.generateReport(emp);
        
        System.out.println("\n💡 See! Each class has a specific responsibility");
        System.out.println("   Easy to change and understand!\n");
        
        // ========== O - Open/Closed ==========
        System.out.println("━━━━━ O - Open/Closed Principle ━━━━━");
        System.out.println("Open for extension, closed for modification\n");
        
        AreaCalculator calc = new AreaCalculator();
        
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(10, 5);
        Shape triangle = new Triangle(10, 8);
        
        System.out.println("Circle area: " + calc.calculateArea(circle));
        System.out.println("Rectangle area: " + calc.calculateArea(rectangle));
        System.out.println("Triangle area: " + calc.calculateArea(triangle));
        
        System.out.println("\n💡 Added new shape without modifying old code!");
        System.out.println("   Just created new class\n");
        
        // ========== L - Liskov Substitution ==========
        System.out.println("━━━━━ L - Liskov Substitution Principle ━━━━━");
        System.out.println("Child class should replace parent class\n");
        
        SparrowGood sparrow = new SparrowGood();
        OstrichGood ostrich = new OstrichGood();
        
        System.out.print("Sparrow: ");
        sparrow.move();
        
        System.out.print("Ostrich: ");
        ostrich.move();
        
        System.out.println("\n💡 Each bird moves correctly");
        System.out.println("   No exceptions!\n");
        
        // ========== I - Interface Segregation ==========
        System.out.println("━━━━━ I - Interface Segregation Principle ━━━━━");
        System.out.println("Break large interfaces into smaller ones\n");
        
        HumanWorkerGood human = new HumanWorkerGood();
        RobotWorkerGood robot = new RobotWorkerGood();
        
        System.out.println("Human:");
        human.work();
        human.eat();
        human.sleep();
        human.getSalary();
        
        System.out.println("\nRobot:");
        robot.work();
        
        System.out.println("\n💡 Robot implements only necessary methods");
        System.out.println("   No unnecessary implementations!\n");
        
        // ========== D - Dependency Inversion ==========
        System.out.println("━━━━━ D - Dependency Inversion Principle ━━━━━");
        System.out.println("High-level shouldn't depend on low-level\n");
        
        // Start with MySQL
        Database mysqlDb = new MySQLDatabaseGood();
        UserService userService1 = new UserService(mysqlDb);
        userService1.saveUser("Rahim");
        
        // Easy switch to MongoDB - no code changes!
        Database mongoDb = new MongoDBDatabase();
        UserService userService2 = new UserService(mongoDb);
        userService2.saveUser("Karim");
        
        // Can also switch to PostgreSQL
        Database postgresDb = new PostgreSQLDatabase();
        UserService userService3 = new UserService(postgresDb);
        userService3.saveUser("Salam");
        
        System.out.println("\n💡 Changed database without modifying UserService!");
        System.out.println("   Flexible because depends on interface!\n");
        
        // ========== Summary ==========
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║                SOLID PRINCIPLES - Summary                 ║");
        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        System.out.println("║                                                           ║");
        System.out.println("║ S - Single Responsibility                                 ║");
        System.out.println("║     ➜ One class, one responsibility                      ║");
        System.out.println("║     ➜ Easy to change, easy to understand                 ║");
        System.out.println("║                                                           ║");
        System.out.println("║ O - Open/Closed                                           ║");
        System.out.println("║     ➜ Open for extension                                 ║");
        System.out.println("║     ➜ Closed for modification                            ║");
        System.out.println("║     ➜ Add new features without changing old code         ║");
        System.out.println("║                                                           ║");
        System.out.println("║ L - Liskov Substitution                                   ║");
        System.out.println("║     ➜ Child can replace parent                           ║");
        System.out.println("║     ➜ No unexpected behavior                             ║");
        System.out.println("║                                                           ║");
        System.out.println("║ I - Interface Segregation                                 ║");
        System.out.println("║     ➜ Break large interfaces                             ║");
        System.out.println("║     ➜ Implement only necessary methods                   ║");
        System.out.println("║                                                           ║");
        System.out.println("║ D - Dependency Inversion                                  ║");
        System.out.println("║     ➜ Depend on abstractions, not concretes              ║");
        System.out.println("║     ➜ Flexible, easily changeable                        ║");
        System.out.println("║                                                           ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        
        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("  ║                    Why SOLID is Important?                ║");
        System.out.println("  ╠═══════════════════════════════════════════════════════════╣");
        System.out.println("  ║ ✓ Code becomes maintainable                               ║");
        System.out.println("  ║ ✓ Testing becomes easy                                    ║");
        System.out.println("  ║ ✓ Adding new features is easy                             ║");
        System.out.println("  ║ ✓ Fewer bugs                                              ║");
        System.out.println("  ║ ✓ Easy to work in team                                    ║");
        System.out.println("  ║ ✓ Code becomes reusable                                   ║");
        System.out.println("  ╚═══════════════════════════════════════════════════════════╝");
    }
}