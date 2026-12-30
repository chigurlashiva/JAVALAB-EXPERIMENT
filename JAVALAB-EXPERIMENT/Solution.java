// class employee{

// }
// class employee{

// }
// mutator or setters
// class employee{
//     private String empname="lucky";
//     private int age=20;
//     public String getName(){
//         return empname;
//     }

//     public int getAge() {
//         return age;
//     }
//     public void setAge(int a){
//         age=a;
//     }

// } 
// public class java {
//     public static void main(String[] args) {
//         employee e = new employee();
//         System.out.println(e.getName());
//         System.out.println(e.getAge());
//         e.setAge(25);
//         System.out.println(e.getAge());


//     }    
// }
// information hiding
// class employee{
//     private String empname="lucky";
//     private int age=20;
//     public String getName(){
//         return empname;
//     }

//     public int getAge() {
//         return age;
//     }
//     public void setAge(int a){
//         if(a>10){
//             age=a;
//         }
//     }

// } 
// public class java {
//     public static void main(String[] args) {
//         employee e = new employee();
//         System.out.println(e.getName());
//         System.out.println(e.getAge());
//         e.setAge(25);
//         System.out.println(e.getAge());


//     }    
// }
// class student{
//     public static void main(String args[]){
//         int age=20;
//         String name="Ram";
//         int rollno=101;

//         System.out.println(rollno);
//         System.out.println(name);
//         System.out.println(age);
//     }
// }

// class welcome{
//     void display(){
//         System.out.println("Welcome to MRV");
//     }
//     public static void main(String args[]){
//         welcome obj=new welcome();
//         obj.display();
//     }
// }

// class addition{
//     void add(int a,int b){
//         int result = a+b;
//         System.out.println("result:"+result);
//     }
//     public static void main(String[] args){
//         addition a = new addition();
//         a.add(20,30);
//     }
// }

//method without parameters and with return values
// class sample{
//     int square(){
//         int num = 5;
//         int result = num*num;
//         return result;
//     }
//     public static void main(String[] args) {
//         sample s = new sample();
//         System.out.println(s.square());
//     }
// }

// class multiplication{
//     int product(int a,int b,int c){
//         int res=a*b*c;
//         return res;

//     }

//     public static void main(String[] args) {
//         multiplication m=new multiplication();
//         System.out.println(m.product(5,10 , 15));
//     }
// }

// class example{
//     static void display(){
//         System.out.println("Welcome to Java class");
//     }
//     void display1(){
//         System.out.println("Welcome to MRV");
//     }
//     public static void main(String[] args) {
//         example obj=new example();
//         example.display();
//         obj.display1
//         ();
//     }
// }

//default constructor
// class student{
//     int age;
//     String name;

//     public static void main(String args[]){
//         student s1=new student();
//         System.out.println(s1.age);
//         System.out.println(s1.name);
//     }  
// }

//parameterized constructor
// class student{
//     String name;
//     int age;
//     student(String n,int a){
//         name = n;
//         age = a;
//     }
//     public static void main(String[] args) {
//         student s1 = new student("Abhi", 18);
//         student s2 = new student("sushanth",25);
//         System.out.println(s1.name+" "+s1.age);
//          System.out.println(s2.name+" "+s2.age);
//     }
// }

//using this keyword to refer current class varialbes
// class employee{
//     String empname = "Kavya";
//     void display(){
//         String empname="sony";
//         System.out.println("local name:" +empname);
//         System.out.println("instance name:" +this.empname);
//     }
//     public static void main(String[] args) {
//         employee e=new employee();
//         e.display();
//     }
// }

// class student{
//     String name = "Abhi";
//     int age;
// }
// class aiml_f{
//     public static void main(String[] args) {
//         student s = new student();
//         System.out.println(s.name);
//     }
// }

//private field and method
// class employee{
//     private String empname = "Kavya";
//     public static void main(String[] args) {
//         employee e=new employee();
//         System.out.println(e.empname);
//     }
// }

//accessors or getter method
// class student{
//     private String name = "Abhi";
//     private int age = 18;

//     public String getName(){
//         return name;
//     }
//     public int getAge(){
//         return age;
//     }
// }
// class aiml_f{
//     public static void main(String[] args) {
//         student s=new student();
//         System.out.println(s.getName());
//         System.out.println(s.getAge());
//     }
// }

//mutators or setters
// class employee{
//     private String empname = "Nithin";
//     private int age = 20;
//     public String getEmpname(){
//         return empname;
//     }
//     public int getAge(){
//         return age;
//     }
//     //setter method or mutators
//     public void setAge(int age){
//         this.age = age;
//     }
// }
// class aiml_f{
//     public static void main(String[] args) {
//         employee e = new employee();
//         System.out.println(e.getEmpname());
//         System.out.println(e.getAge());
//         e.setAge(21);
//         System.out.println(e.getAge());
//     }
// }

// class lab_1 {
//     static class Book {
//         String Book_name;
//         String author;
//         double price;

//         // Default constructor
//         Book() {
//             Book_name = "Unknown";
//             author = "Unknown";
//             price = 0.0;
//         }

//         // Parameterized constructor
//         Book(String Book_name, String author, double price) {
//             this.Book_name = Book_name;
//             this.author = author;
//             this.price = price;
//         }

//         // Overloaded constructor
//         Book(String Book_name, String author) {
//             this(Book_name, author, 0.0);
//         }

//         void display() {
//             System.out.println("Book Name: " + Book_name);
//             System.out.println("Author: " + author);
//             System.out.println("Price: " + price);
//             System.out.println();
//         }
//     }

//     public static void main(String[] args) {
//         Book defaultBook = new Book();
//         Book twoFieldBook = new Book("Java Basics", "James Gosling");
//         Book parameterizedBook = new Book("Effective Java", "Joshua Bloch", 450.0);

//         defaultBook.display();
//         twoFieldBook.display();
//         parameterizedBook.display();
//     }
// }
// class animal{
//     String color="black";
// }
// class dog extends animal{
//     String color ="brown";
// }
// class cat extends animal{
//     String color ="white";
//     void display(){
//         System.out.println(color);
//         System.out.println(super.color);
//     }
// }
// class aiml_f{
//     public static void main(String[] args) {
//         cat c= new cat();
//         c.display();
//     }
// }
// class animal{
//     void eat(){
//         System.out.println("animal is eating");
//     }
// }

// class dog extends animal{
//     void eat(){
//         super.eat();
//         System.out.println("dog is eating");
//     }
// }
// class cat extends animal{
//     void eat(){
//         System.out.println("cat is eating");
//     }
// }
// class aiml_f{
//     public static void main(String[] args) {
//         dog d = new dog();
//         d.eat();
//     }

// method overrding
// class vehicle{
//     void run(){
//         System.out.println("vehicle is running");
//     }
// }
// class car extends vehicle{
//     void start(){
//         System.out.println("car is starting");
//     }
// }
// class bike extends vehicle{
//     void start(){
//         System.out.println("bike is starting");
//     }
// }
// class aiml_f{
//     public static void main (String[]args){
//         bike b = new bike();
//         b.start();
//         b.run();
//         car c= new car();
//         c.run();
//     }
// }
// instance of operator
// class animal{
// }
// class dog extends animal{

// }
// class cat extends animal{

// }
// class aiml_f{
//     public static void main(String[] args){
//         cat c= new cat();
//         System.out.println(c instanceof cat);
//         System.out.println(c instanceof animal);
//     }
// }
// dynamic method dispatch
// class vehicle{
//     void run(){
//         System.out.println("vehicle is running");
//     }
// }
// class car extends vehicle{
//     void start(){
//         System.out.println("car is starting");
//     }
// }
// class bike extends vehicle{
//     void start(){
//         System.out.println("bike is starting");
//     }
// }
// class aiml_f{
//     public static void main(String[] args){
//         vehicle v;
//         v=new car();
//         v.run();
//         v=new bike();
//         v.run();
//     }
// }
// // overrding tostring method
// class student{
//     String name="Srija";
//     int id=101;
//     public String toString(){
//         return name+" "+id;
//     }
//     public static void main(String[] args) {
//         student s=new student();
//         System.out.println(s);
//     }
// }
// // ovrriding equals method
// class student{
//     int id;
//     student(int id){
//         this.id=id;
//     }
//     public 
// }
// class aiml_f{
//     public static void main(String[] args) {
//         student s1=new student(101);
//         student s2=new student(101);
//         System.out.println(s1.equals(s2));
//     }
// }

//overriding equals method
// class student{
//   int id;
//   student(int id){
//     this.id = id;
//   }
//   public boolean equals (Object obj)
//   {
//     student s = (student)obj;
//     return this.id==s.id;
//   }
// }
// class aiml_f{
//   public static void main(String[] args) {
//     student s1 = new student( 101);
//     student s2 = new student( 101);
//     System.out.println(s1.equals(s2));
//   }
// }

// class Employee {
//     void work() {
//         System.out.println("Employee is working");
//     }
// }

// class Manager extends Employee {
//     void manage() {
//         System.out.println("Manager is managing");
//     }
// }

// class Developer extends Employee {
//     void code() {
//         System.out.println("Developer is coding");
//     }
// }

// class aiml_f {
//     public static void main(String[] args) {
//         Manager m = new Manager();
//         m.work();
//         m.manage();

//         Developer d = new Developer();
//         d.work();
//         d.code();
//     }
// }

// interface
// interface Animal {
//     default void eat(){
//         System.out.println("Animal is eating");
//     }
// }
// class Dog implements Animal {
//     public void bark() {
//         System.out.println("Dog is eating");
//     }
// }
// class aiml_f{
//     public static void main(String[] args) {
//         Dog d = new Dog();
//         d.eat();
//         d.bark();
//     }
// }
//  Model a Book or Vehicle class with fields and default, parameterised and overloaded constructors, and write a driver class that creates several objects to demonstrate every constructor
class book{
    String title;
    String author;
    double price;
    book(){
        title = "java basics";
        author = "unknown";
        price = 200;
    }
    book(String t, String a){
        title = t;
        author = a;
        price = 150;
    }
    book(String t, String a, double p){
        title = t;
        author = a;
        price = p;
    }
    void display(){
        System.out.println("book title:"+title);
        System.out.println("author:"+author);
        System.out.println("price:"+price);
    }
}
public class Solution {
    public static void main(String[] args) {
        book b = new book();
        b.display();
        book b1 = new book("python","Raman");
        b1.display();
        book b2 = new book("data structures","Ram",270);
        b2.display();
    }
}
