# DCIT 201 Assignment 1

Name: Basky Somaila
Student ID: 22484674
Course: DCIT 201 - Programming I

## Question 1: Encapsulation

### Why is there no setBalance() method?

The setBalance() method is not provided because the
wallet balance should only be changed through controlled
methods such as deposit(), withdraw(), and transfer().
This prevents unauthorized changes to the balance.

### Why is there no getPin() method?

The getPin() method is not provided because the PIN
is confidential. Allowing other classes to retrieve
the PIN could compromise the wallet's security.

### What could go wrong if balance were public?

If balance were public, other classes could modify
it directly without checking the wallet rules.
This could allow negative balances, unauthorized
transactions, and incorrect financial records.

## Question 2: Inheritance

### Class Hierarchy

Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

### Why can't getRegistrationNumber() be overridden?

The getRegistrationNumber() method is declared
final in the Vehicle class.

A final method cannot be overridden by a subclass.
This prevents subclasses from changing the
implementation of the method.

Attempting to override it in Taxi produces
a compilation error.

## Question 3: Polymorphism

### Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through
method overloading in the Payroll class.

The two calculateBonus() methods have the same name
but accept different numbers of parameters.

Java determines which method to call at compile time.

### Run-Time Polymorphism

Run-time polymorphism is demonstrated through
method overriding.

The HourlyEmployee and CommissionEmployee classes
override the calculatePay() method inherited from
Employee.

The different employee objects are stored in an
Employee[] array.

Java determines which calculatePay() method to
execute based on the actual object type at runtime.

### Why Does Each Employee Print the Correct Role?

Each employee prints the correct role because
the toString() method calls getRole().

Java uses dynamic method dispatch to call the
getRole() method belonging to the actual object.

Therefore, even though the array is declared as
Employee[], each employee displays its correct role.

## Question 4: Abstraction

### Why is Notification an abstract class?

Notification is an abstract class because it
provides common properties and methods shared
by all notification types.

It contains the recipient, message, and send()
method.

The abstract methods getChannel(),
isValidRecipient(), and getCost() must be
implemented by the subclasses.

### Why is Schedulable an interface?

Schedulable is an interface because it defines
a scheduling capability that different classes
can implement.

SmsNotification and EmailNotification implement
Schedulable because they support scheduling.

PushNotification does not implement Schedulable.

### Why can't Notification be instantiated?

Notification cannot be instantiated directly
because it is an abstract class.

Java requires an object to be created from
a concrete subclass that implements all
abstract methods.

### Compiler Error: Abstract Class

When attempting to instantiate the abstract Notification class, the following compiler error occurred:

```text
AbstractTest.java:11: error: Notification is abstract; cannot be instantiated
        Notification notice = new Notification(
                              ^
1 error
```

### Explanation

The error occurred because Notification is an abstract class.

Java does not allow an abstract class to be instantiated directly.

Instead, objects must be created using concrete subclasses such as SmsNotification, EmailNotification, or PushNotification.

## How to Run the Programs

Requirements:
- Java JDK 17 or later
- VS Code or a terminal

### Question 1: Encapsulation

```powershell
cd q1-encapsulation
javac MoMoWallet.java WalletTest.java
java WalletTest
```

### Question 2: Inheritance

Return to the main assignment folder before running:

```powershell
cd q2-inheritance
javac Vehicle.java Trotro.java Taxi.java IntercityBus.java VipBus.java VehicleTest.java
java VehicleTest
```

### Question 3: Polymorphism

Return to the main assignment folder before running:

```powershell
cd q3-polymorphism
javac Employee.java HourlyEmployee.java CommissionEmployee.java Intern.java Payroll.java PayrollTest.java
java PayrollTest
```

### Question 4: Abstraction

Return to the main assignment folder before running:

```powershell
cd q4-abstraction
javac Notification.java Schedulable.java SmsNotification.java EmailNotification.java PushNotification.java NotificationService.java NotificationTest.java
java NotificationTest
```

## AI Tool Usage Declaration

I used Microsoft Copilot to assist with this assignment.

The AI tool helped me understand object-oriented
programming concepts, and identify
compilation errors, troubleshoot programs, and
prepare documentation.

I compiled and tested the programs using VS Code.

## Program Outputs

### Question 4: Abstraction

```text
=== NOTIFICATION TEST ===
SMS | Recipient: 0241234567 | Message: Your examination timetable is ... | Cost: GHS 0.05
SMS | Recipient: 0559876543 | Message: Important faculty announcement... | Cost: GHS 0.10
Email | Recipient: student@ug.edu.gh | Message: Your examination results are a... | Cost: GHS 0.00
Push | Recipient: tok_123456789 | Message: You have a new faculty notific... | Cost: GHS 0.00
Failed: Invalid recipient 12345
Total Cost: GHS 0.15
=== SCHEDULED NOTIFICATIONS ===
SMS scheduled for 2026-12-25 10:00 to 0241234567
SMS scheduled for 2026-12-25 10:00 to 0559876543
Email scheduled for 2026-12-25 10:00 to student@ug.edu.gh
```

### Question 3: Polymorphism

```text
=== STAFF PAYROLL TEST ===
ID: EMP001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 3500.00
ID: EMP002 | Name: Kofi Asante | Role: Hourly | Pay: GHS 3800.00
ID: EMP003 | Name: Akosua Boateng | Role: Commission | Pay: GHS 2500.00
ID: EMP004 | Name: Yaw Osei | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 11000.00
10% Bonus: GHS 350.00
15% Bonus: GHS 525.00

=== EMPLOYEE DESCRIPTIONS ===
Ama Mensah is on a fixed amount.
Kofi Asante worked 180.0 hours.
Akosua Boateng made sales of GHS 10000.0
Yaw Osei is on a fixed amount.
```

### Question 2: Inheritance

```text
=== TRANSPORT FARE TEST ===
Reg: GR-1234-24 | Capacity: 15 | Route: Legon to Madina
Fare for 20 km: GHS 21.00

Reg: GT-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-2345-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GR-9876-24 | Capacity: 50 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Question 1: Encapsulation

```text
=== MOBILE MONEY WALLET TEST ===
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Successful withdrawal: true
Transfer: true
Insufficient balance: false
Daily limit exceeded: false
PIN changed: true
Invalid phone caught: Invalid phone number

=== FINAL WALLET DETAILS ===
Ama Mensah (024****567): GHS 5500.00
Kofi Asante (055****543): GHS 500.00
```

## GitHub Repository

https://github.com/Basky0541/dcit201-assignment1-java-22484674