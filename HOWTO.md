Transport Management System (OOP Project)

Project Description

This project is a simple Transport Management System developed using Object-Oriented Programming (OOP) principles in Java. The system simulates a basic public transport environment where a bus travels along a route and a passenger pays a fare based on the distance travelled.

The program demonstrates key OOP concepts such as:

- Encapsulation – Data members are declared private and accessed through methods.
- Inheritance – Classes such as "Bus" inherit from the abstract class "Vehicle".
- Abstraction – Abstract classes ("Vehicle", "Person") define general behaviors that subclasses must implement.
- Interfaces – Interfaces ("Trackable", "Payable") define behaviors that classes must implement.
- Method Overriding – The "fare()" method in the "Bus" class overrides the abstract method defined in "Vehicle".
- Constructor Usage – Constructors are used to initialize objects such as "Route", "Bus", and "Passenger".

The system allows users to enter transport data dynamically such as:

- Route distance
- Bus ID
- Fare rate per kilometer
- Passenger name
- Passenger balance
- Bus location (latitude and longitude)

Using this information, the program calculates the fare, processes passenger payment, and displays vehicle tracking information.

---

How the Program Works

1. The program prompts the user to enter route distance.
2. A "Route" object is created with the given distance.
3. The user enters a Bus ID and fare rate per kilometer.
4. A "Bus" object is created using the route information.
5. The user enters passenger information.
6. A "Passenger" object is created.
7. The bus calculates the fare based on route distance.
8. The passenger attempts to pay the fare.
9. The user enters the bus location.
10. The program displays the location and total vehicles created.

---

Exceptions Implemented

To make the program robust and safe, exception handling was implemented using:

- "try"
- "catch"
- "finally"

1. InputMismatchException Handling

The program uses a general "Exception" catch block to handle invalid input types.

Example scenario:

- If the program expects a number (e.g., route distance) but the user enters text, Java throws an exception.

Example:

Enter route distance (km): ten

Without exception handling, the program would crash.
With exception handling, the program displays an error message instead.

Error message shown:

Invalid input! Please enter the correct data type.

---

2. Try Block

The "try" block contains the code where user input and object creation occur.

Example:

try {
    double distance = input.nextDouble();
}

If any error occurs inside this block, it will be handled by the "catch" block.

---

3. Catch Block

The "catch" block handles errors that occur during program execution.

Example:

catch (Exception e) {
    System.out.println("Invalid input! Please enter correct data.");
}

This prevents the program from crashing when incorrect input is entered.

---

4. Finally Block

The "finally" block always executes whether an exception occurs or not.

Example:

finally {
    input.close();
}

Purpose:

- Close the "Scanner" object
- Release system resources
- Ensure proper program termination

---

Program Requirements

To run this program you need:

- Java JDK installed
- A Java IDE such as:
  - IntelliJ IDEA
  - Eclipse
  - NetBeans
  - VS Code

---

How to Run the Program

1. Save the Java file as:

TransportSystem.java

2. Compile the program:

javac TransportSystem.java

3. Run the program:

java TransportSystem

4. Follow the prompts and enter the required information.

---

Example Program Output

Enter route distance (km): 10
Enter Bus ID: B1
Enter fare rate per km: 2
Enter passenger name: John
Enter passenger balance: 100
B1 started
Calculated Fare: 20.0
Role: Passenger
John paid 20.0
Enter bus latitude: -1.28
Enter bus longitude: 36.82
Location: -1.28, 36.82
Total Vehicles Created: 1
Program execution completed.

---

Conclusion

This project demonstrates the use of Object-Oriented Programming and exception handling to build a simple but robust transport system simulation. By combining OOP principles with dynamic user input and error handling, the program becomes more flexible, user-friendly, and resistant to runtime errors.
