// class Employee {
//     String name;
//     int age;
//     int sallary;

//     public void infoEmployee() {
//        System.out.println(this.name);
//        System.out.println("He is from pakistan , punjab , DGK.");
//     } 

//     public void infoEmployee2() {
//         System.out.println(this.name);
//         System.out.println("He s from Pakistan, punjab , LYK.");
//     }
// }



// public class Oops {
//     public static void main(String[] args) {
//         Employee e1 = new Employee();
//         e1.name = "chapri";
//         e1.age = 47;
//         e1.sallary = 350;

//         Employee e2 = new Employee();
//         e2.name = "Lofar";
//         e2.age = 77;
//         e2.sallary = 53874;

//         e1.infoEmployee();
//         e2.infoEmployee2();

//     }
// }




//=================================================


// class Employee {
//     String name;
//     int age;
//     int sallary;

//     public void infoEmployee() {
//         System.out.println(this.name);
//         System.out.println("He is from pakistan , punjab , DGK.");
//     }

//     public void infoEmployee2() {
//         System.out.println(this.name);
//         System.out.println("He s from Pakistan, punjab , LYK.");
//     }

//     Employee() {
//         System.out.println("Constructer of Employee Object");
//     }
// }


// class Hacker {
//     String nickname;
//     int age;
//     char gender;



//     public void infoHacker() {
//         System.out.println(this.nickname);
//         System.out.println(this.age);
//         System.out.println(this.gender);
//         System.out.println("He is Anonyous.");
//     }


//     Hacker() {
//         System.out.println("Constructer of Hacker Object");
//     }
// }


// public class Oops {
//     public static void main(String[] args) {
//         Employee e1 = new Employee();
//         e1.name = "chapri";
//         e1.age = 47;
//         e1.sallary = 350;


//         Employee e2 = new Employee();
//         e2.name = "Lofar";
//         e2.age = 77;
//         e2.sallary = 53874;


//         e1.infoEmployee();
//         e2.infoEmployee2();


//        Hacker h1 = new Hacker();
//        h1.nickname  = "Dark Wolf";
//        h1.age = 17;
//        h1.gender = 'M';

//        h1.infoHacker();

//     }
// }




//=========================================================


// class Car {

//     String brand;
//     int year;
//     String color;
//     int speed;
//     int price;
//     String country;



//     public void carInformation() {
//         System.out.println("Car information is below:");
//         System.out.println("Brand: " + this.brand);
//         System.out.println("Year: " + this.year);
//         System.out.println("Color: " + this.color);
//         System.out.println("Speed: " + this.speed + " km/h");
//         System.out.println("Price: " + this.price + " Rupees");
//         System.out.println("Country: " + this.country);
//     }

//     Car(String brand, int year, String color, int speed, int price, String country) {
//         this.brand = brand;
//         this.year = year;
//         this.color = color;
//         this.speed = speed;
//         this.price = price;
//         this.country = country;
//     }
// }


// public class Oops {

//     public static void main(String[] args) {
        
//         Car c1 = new Car("Toyoto", 2024, "Black", 350, 7104580, "Pakistan");
//         c1.carInformation();

//     }
// }



// =========================================================


// class Student {

//     String name;
//     int age;
//     char grade;
//     String course;


//     public void studentInformation() {
//         System.out.println(this.name);
//         System.out.println(this.age);
//         System.out.println(this.grade);
//         System.out.println(this.course);
//     }


//     Student(Student s2) {
//         this.name = s2.name;
//         this.age = s2.age;
//         this.grade = s2.grade;
//         this.course = s2.course;
//     }

//     Student() {

//     }

// }


// public class Oops {

//     public static void main(String[] args) {
        
//         Student s1 = new Student();
//         s1.name = "Saqlain";
//         s1.age = 17;
//         s1.grade = 'A';
//         s1.course = "Object Oriented Programming ( OOPs )";

//         Student s2 = new Student(s1);
//         s2.studentInformation();

 
//     }
// }



// =========================================================


// class User {
//     String name;
//     int age;
//     String email;


//     public void userInformation() {
//         System.out.println(this.name);
//         System.out.println(this.age);
//         System.out.println(this.email);
//     }

//     User(User u2) {
//         this.name = u2.name;
//         this.age = u2.age;
//         this.email = u2.email;
//     }

//     User() {

//     }

// }


// public class Oops {

//     public static void main(String[] args) {
        
//         User u1 = new User();
//         u1.name = "Any One";
//         u1.age = 999;
//         u1.email = "anyone@gmail.com";


//         User u2 = new User(u1);
//         u2.userInformation();

//     }
// }


//====================================================================================================================================================


// class Unknown {
//     String name;
//     int age;
//     String email;

//     public void unknownInformation(String name) {
//         System.out.println(name);
//     }
    
//     public void unknownInformation(int age) {
//         System.out.println(age);
//     }

//     public void unknownInformation(int age, String email) {
//         System.out.println(age + " " + email);
//     }

//     public void unknownInformation(String name , int age , String email) {
//         System.out.println(name + " " + age + " " + email);
//     }


// }



// public class Oops {

//     public static void main(String[] args) {

//         Unknown u1 = new Unknown();
//         u1.name = "Not Found";
//         u1.age = 99999;
//         u1.email = "Unable to detect";

//         u1.unknownInformation(u1.name);
//         u1.unknownInformation(u1.age);
//         u1.unknownInformation(u1.age , u1.email);
//         u1.unknownInformation(u1.name , u1.age , u1.email);
//     }
// }



// =========================================================


// class Unknown {
//     String name;
//     int age;
//     String email;

//     public void unknownInformation(String name) {
//         if (name.equals("Not Found")) {
//             System.out.println("Name is not available.");
//         } else {
//             System.out.println("Name: " + name);
//         }
//     }

//     public void unknownInformation(int age) {
//         if (age > 120) {
//             System.out.println("Age seems invalid!");
//         } else {
//             System.out.println("Age: " + age);
//         }
//     }

//     public void unknownInformation(int age, String email) {
//         if (email.contains("@")) {
//             System.out.println("Age: " + age + ", Email: " + email);
//         } else {
//             System.out.println("Invalid email provided.");
//         }
//     }

//     public void unknownInformation(String name, int age, String email) {
//         if (name.equals("Not Found") || email.equals("Unable to detect")) {
//             System.out.println("Incomplete information provided.");
//         } else {
//             System.out.println("Name: " + name + ", Age: " + age + ", Email: " + email);
//         }
//     }
// }

// public class Oops {
//     public static void main(String[] args) {
//         Unknown u1 = new Unknown();
//         u1.name = "Not Found";
//         u1.age = 99999;
//         u1.email = "Unable to detect";

//         u1.unknownInformation(u1.name);
//         u1.unknownInformation(u1.age);
//         u1.unknownInformation(u1.age, u1.email);
//         u1.unknownInformation(u1.name, u1.age, u1.email);

//         u1.name = "John Doe";
//         u1.age = 30;
//         u1.email = "john.doe@example.com";

//         u1.unknownInformation(u1.name);
//         u1.unknownInformation(u1.age);
//         u1.unknownInformation(u1.age, u1.email);
//         u1.unknownInformation(u1.name, u1.age, u1.email);
//     }
// }



// =========================================================


// class StudentGradingSystem {
//     String name;
//     int score;

//     public void StudentGradingSystemInformation(String name) {
//         if (name.equals("John")) {
//             System.out.println("Enter student's name: " + name);
//         } else {
//             System.out.println("Student not Found");
//         }
//     }

//     public void StudentGradingSystemInformation(int score) {
//         if (score >= 90 && score <= 100) {
//             System.out.println( name + "'s Grade:" + " A (Excellent)");
//         } else if (score >= 80 && score <= 89) {
//             System.out.println(name + "'s Grade:" + " B (Good)");
//         } else if (score >= 70 && score <= 79) {
//             System.out.println(name + "'s Grade:" + " C (Satisfactory)");
//         } else if (score >= 60 && score <= 69) {
//             System.out.println(name + "'s Grade:" + " D (Needs Improvement)");
//         } else if (score < 60) {
//             System.out.println(name + "'s Grade:" + " F (Fail)");
//         } else if (score < 0 || score > 100) {
//             System.out.println("Invalid score. Please enter a valid score between 0 and 100");
//         } else if (score > 100) {
//             System.out.println("Terminating program due to invalid score");
//         }
//     }
// }


// public class Oops {

//     public static void main(String[] args) {
//         StudentGradingSystem s1 = new StudentGradingSystem();
//         s1.name = "John";
//         s1.score = 85;
//         s1.StudentGradingSystemInformation(s1.name);
//         s1.StudentGradingSystemInformation(s1.score);
//         System.out.println(" ");


//         s1.name = "Handrics";
//         s1.score = 93;
//         s1.StudentGradingSystemInformation(s1.name);
//         s1.StudentGradingSystemInformation(s1.score);
//         System.out.println(" ");
        

//         s1.name = "John";
//         s1.score = 78;
//         s1.StudentGradingSystemInformation(s1.name);
//         s1.StudentGradingSystemInformation(s1.score);
//         System.out.println(" ");


//         s1.name = "John";
//         s1.score = 65;
//         s1.StudentGradingSystemInformation(s1.name);
//         s1.StudentGradingSystemInformation(s1.score);
//         System.out.println(" ");


//         s1.name = "John";
//         s1.score = 54;
//         s1.StudentGradingSystemInformation(s1.name);
//         s1.StudentGradingSystemInformation(s1.score);
//         System.out.println(" ");


//         s1.name = "John";
//         s1.score = -2;
//         s1.StudentGradingSystemInformation(s1.name);
//         s1.StudentGradingSystemInformation(s1.score);
//         System.out.println(" ");


//         s1.name = "John";
//         s1.score = 101;
//         s1.StudentGradingSystemInformation(s1.name);
//         s1.StudentGradingSystemInformation(s1.score);
//         System.out.println(" ");

//     }
// }




// =========================================================  Inheritence 


// class Shape {
//     String color;


//     public void showColor() {
//         System.out.println("Color of Shape is: " + this.color);
//     }

// }

// class Circle extends Shape {

// }


// public class Oops {

//     public static void main(String[] args) {
//         Circle c1 = new Circle();
//         c1.color = "Red";

//         c1.showColor();
//     }
// }




// ========================================================= 



// single-level inheritence

// class Animal {
//     String name;

//     public void eat() {
//         System.out.println(this.name + " is eating.");
//     }
// }


// class BigAnimal extends Animal {
//     public void sleep() {
//         System.out.println(this.name + " is sleeping.");
//     }
// }

// public  class Oops {

//     public static void main(String[] args) {
//         BigAnimal b1 = new BigAnimal();
//         b1.name = "Wolf";

//         b1.eat();
//         b1.sleep();
//     }
// }


// =========================================================


// Multi-level inheritence


// class Shape {

//     public void area(int l , int h) {
//         System.out.println("Area is: " + l*h );
//     }

// }

// class Triangle extends Shape {

//     public void area() {
//         System.out.println("This is Triangle");
//     }

// }

// class RightTriangle extends Triangle {

//     public void area() {
//         System.out.println("This is Right Triangle");
//     }

// }


// public class Oops {

//     public static void main(String[] args) {

//        Shape s1 = new Shape();
//        s1.area(12, 34);
//     }
// }


// =========================================================


// Heirarcheal Inheritance

// class Fruit {
//     public void Name() {
//         System.out.println("Fruit is ripe");
//     }
// }

// class Mango extends Fruit {
//     public void Name() {
//         System.out.println("Fruit is Mango");
//     }
// }

// class Apple extends Fruit {
//     public void Name() {
//         System.out.println("Fruit is Apple");
//     }
// }

// class Grapes extends Fruit {
//     public void Name() {
//         System.out.println("Fruit is Grapes");
//     }
// }


// public class Oops {

//     public static void main(String[] args) {
//         Fruit f1 = new Fruit();
//         f1.Name();

//         Apple a1 = new Apple();
//         a1.Name();

//         Mango m1 = new Mango();
//         m1.Name();

//         Grapes g1 = new Grapes();
//         g1.Name();
//     }
// }


// =========================================================


// Hybrid Inheritance

// class Weapon {
//     public void use() {
//         System.out.println("This Weapon is Amazing");
//     }
// }

// class Ak47 extends Weapon {
//     public void AkDetails() {
//         System.out.println("Most Bluddy Weapon in the world");
//     }
// }

// class Glock extends Weapon {
//     public void GlockDetails() {
//         System.out.println("Unique small weapon");
//     }
// }

// interface Blasts {
//     public void blast();
// }

// class Sniper extends Weapon implements Blasts {
//     public void SnipDetails() {
//         System.out.println("Amazing for catching head snaps");
//     }

//     @Override
//     public void blast() {
//         System.out.println("Now it is Big Blast time");
//     }
// }


// public class Oops {

//     public static void main(String[] args) {
//         Ak47 a1 = new Ak47();
//         a1.use();
//         a1.AkDetails();

//         Glock g1 = new Glock();
//         g1.use();
//         g1.GlockDetails();

//         Sniper s1 = new Sniper();
//         s1.use();
//         s1.SnipDetails();
//         s1.blast();
//     }
// }


// =========================================================



// import bank.Account;

// public class Oops {
//     public static void main(String[] args) {

//         Account account1 = new Account();
//         account1.name = "Dark Wolf";

//         System.out.println(account1.name);
//     }
// }



// =========================================================


// public class Oops {

//     public static void main(String[] args) {
        
//         for (int i = 1; i <= 100; i++) {
//             if (i % 3 == 0) {
//                 System.out.println(i + ":" + " Fizz");
//             } else if (i % 5 == 0) {
//                 System.out.println(i + ":" + " Buzz");
//             } else if (i % 3 == 0 && i % 5 == 0) {
//                 System.out.println(i + ":" + " FizzBuzz");
//             }
//         }   
//     }
// }


// =========================================================



public class Oops {

    public static void main(String[] args) {

        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println(i + ":" + " FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println(i + ":" + " Fizz");
            } else if (i % 5 == 0) {
                System.out.println(i + ":" + " Buzz");
            } else if (prime(i)) {
                System.out.println(i + ":" + " Prime");
            }
        }
    }

    public static boolean prime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}