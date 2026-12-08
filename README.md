# oops-in-java-inheritance
 The program uses a base class Shape and derived classes such as Triangle and Circle to show how child classes can inherit properties and behaviors from a parent class. It also introduces the concept of method overloading by defining different area() methods for different shapes.
 # Java Inheritance Example - Shape Area Calculation

## 📖 Description

This project demonstrates the concept of **Inheritance** in **Object-Oriented Programming (OOP)** using Java.

The program uses a base class `Shape` and derived classes such as `Triangle` and `Circle` to show how child classes can inherit properties and behaviors from a parent class. It also introduces the concept of **method overloading** by defining different `area()` methods for different shapes.

## 🎯 OOP Concepts Covered

- **Inheritance** - Child classes inherit from the parent `Shape` class.
- **Method Overloading** - Multiple `area()` methods with different parameters.
- **Code Reusability** - Common functionality is inherited from the base class.
- **Hierarchical Inheritance** - Multiple child classes (`Triangle`, `Circle`) inherit from the same parent class.

## 📂 Class Structure

```text
Shape
├── Triangle
├── Circle
└── EquilateralTriangle (commented out)
```

### Parent Class

#### Shape
Contains a generic `area()` method that prints a message indicating area calculation.

### Child Classes

#### Triangle
Inherits from `Shape` and calculates the area of a triangle using:

Area = (1/2) × Base × Height

#### Circle
Inherits from `Shape` and calculates the area of a circle using:

Area = π × r²

#### EquilateralTriangle (Commented)
An example of multilevel inheritance where `EquilateralTriangle` extends `Triangle`.

## 💻 Technologies Used

- Java
- Object-Oriented Programming (OOP)

## 🚀 How to Run

1. Clone the repository:

```bash
git clone https://github.com/your-username/java-inheritance-shape.git
```

2. Navigate to the project directory:

```bash
cd java-inheritance-shape
```

3. Compile the program:

```bash
javac oops.java
```

4. Run the program:

```bash
java oops
```

## 📚 Learning Outcomes

After completing this project, you will understand:

- How inheritance works in Java.
- How parent and child classes interact.
- How method overloading can be used for different implementations.
- The basics of hierarchical and multilevel inheritance.

## ⚠️ Note

The current implementation contains an empty `main()` method. To observe the inheritance behavior, create objects of `Triangle` and `Circle` inside the `main()` method and call their respective `area()` methods.

## Example

```java
public static void main(String args[]) {
    Triangle t1 = new Triangle();
    t1.area(10, 5);

    Circle c1 = new Circle();
    c1.area(7);
}
```

## Author

Created as a practice project for learning **Java OOPs and Inheritance Concepts**.
