package oopstest;

/* 2marks
   Answer 1:
   		Encapsulation
				It protects data by declaring variables as private and accessing them through getter and setter methods.
	Answer 2:
		Inheritance
				It allows a child class to reuse properties and methods of a parent class.
	Answer 3:
		Method Overloading
				Defining multiple methods with the same name but different parameters is called method overloading.
	Answer 4:
		Method Overriding
				When a child class provides its own implementation of a parent class method, it is called method overriding.
	Answer 5:
		Abstraction
               It hides implementation details and exposes only essential features. Java uses abstract classes and interfaces to 
			   achieve abstraction.
 */

/* 3marks
   Answer 6:
        Method Overloading: Same method name with different parameters in the same class.
                            Example: void add(int a, int b) and void add(int a, int b, int c).
        Method Overriding: Child class provides its own implementation of the parent class method.
                           Example: Parent display() and Child display().
   Answer 7:
        Abstract Class      
             Can have abstract and non-abstract methods.  
             Supports single class inheritance.         
        Interface
             Can have abstract methods and default/static methods. 
             A class can implement multiple interfaces.
   Answer 8:
        Encapsulation: Wrapping data and methods into a single class and protecting data.
        Inheritance: Acquiring properties and methods from a parent class.
        Polymorphism: One method having different implementations.
        Abstraction: Hiding implementation details and showing essential features.
  Answer 9:
        No, a private method cannot be overridden because it is not accessible or inherited by the child class. 
        A method with the same name in the child class is treated as a separate method.
 
 */

class Parent {

    private void display() {
        System.out.println("Parent class method");
    }

    void show() {
        display();
    }
}

class Child extends Parent {

    private void display() {
        System.out.println("Child class method");
    }

    void showChild() {
        display();
    }
}

public class Test {

    public static void main(String[] args) {

        Parent p = new Parent();
        p.show();

        Child c = new Child();
        c.showChild();

    }
}
