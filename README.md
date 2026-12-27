DCIT 201 Assignment 1

Object-Oriented Programming in Java

Student Name: Esther Darko
Index Number: 22464450
Course: DCIT 201


This assignment demonstrates the four major principles of Object-Oriented Programming (OOP) using Java. Each question is implemented in a separate folder.

Question 1: Encapsulation

This question implements a Mobile Money Wallet system.

The program demonstrates:

* Private attributes.
* Deposit and withdrawal operations.
* PIN verification and PIN changing.
* Money transfers between wallets.
* Daily withdrawal limit of GHS 5,000.
* Transaction tracking.
* Phone number validation.
The class has no setBalance() because the balance should only change through deposit, withdrawal and transfer methods that check the rules. It has no getPin() because the PIN is private and should not be exposed to other people.

If the balance were public, anyone could change it directly without depositing or withdrawing money. This could lead to incorrect balances and fraud.
### Program Output
===== MOBILE MONEY TEST =====
Deposit successful.
Invalid deposit amount.
Wrong PIN.
Withdrawal successful.
Transfer successful.
Insufficient balance.
Daily withdrawal limit exceeded.
Withdrawal successful.
PIN changed successfully.
Caught error: Invalid phone number

===== FINAL WALLET DETAILS =====
Owner: Ama Mensah | Phone: 024**567 | Balance: GHS 5000.00
Owner: Kofi Mensah | Phone: 055**567 | Balance: GHS 1500.00

Wallet 1 transactions: 4
Wallet 2 transactions: 1





Question 2: Inheritance

This question implements a vehicle fare calculation system.

The program demonstrates:

* A parent Vehicle class.
* Child classes: Taxi, Trotro, IntercityBus and VipBus.
* Method inheritance and overriding.
* Fare calculation based on distance.
* Use of the final keyword to prevent overriding selected methods.

Class Hierarchy
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
└── VipBus
The getRegistrationNumber() method in Vehicle is declared as final. Therefore, Taxi cannot override it.

Compiler Error:
Cannot override the final method from Vehicle.
This happens because the final keyword prevents subclasses from changing or overriding that method. It helps protect the registration number method from being modified.
### Program Output
Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 35.00
----------------------------
Reg: GR-2345-24 | Capacity: 18 | Route: Legon - Madina
Fare for 20 km: GHS 19.00
----------------------------
Reg: GR-3456-24 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 48.00
----------------------------
Reg: GR-4567-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
----------------------------
Reg: GR-5678-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20 km: GHS 90.00






Question 3: Polymorphism

This question implements an employee payroll system.

The program demonstrates:

* Employee as a parent class.
* HourlyEmployee, CommissionEmployee and Intern subclasses.
* Method overriding.
* Runtime polymorphism.
* Payroll calculations.
* Bonus calculations.

Compile-time polymorphism is demonstrated through method overloading in the two calculateBonus() methods. One method accepts an Employee object, while the other accepts an Employee object and a percentage.
Run-time polymorphism is demonstrated through method overriding in the different employee subclasses.
Although the array type is Employee[], each object uses its own overridden calculatePay() and getRole() methods. This allows each employee to display the correct role and calculate the correct pay.
### Program Output
===== STAFF PAYROLL =====
ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
Ama Mensah receives a monthly salary.
-------------------------
ID: ST002 | Name: Kofi Mensah | Role: Hourly | Pay: GHS 3800.00
Kofi Mensah worked 180 hours.
-------------------------
ID: ST003 | Name: Akosua Owusu | Role: Commission | Pay: GHS 2500.00
Akosua Owusu made sales of GHS 10000.0
-------------------------
ID: ST004 | Name: Yaw Boateng | Role: Intern | Pay: GHS 1200.00
Yaw Boateng receives a fixed stipend.
-------------------------
Total Payroll: GHS 12500.00
Total Bonus: GHS 1250.00

Question 4: Abstraction

This question implements a notification system.
The program demonstrates:

* Abstract classes.
* Interfaces.
* SMS, Email and App Push notifications.
* Recipient validation.
* Notification cost calculation.
* Scheduling notifications.
* Use of polymorphism through a notification service.

The Notification class is abstract because it provides common features for all notification types but cannot be used to create objects directly. It contains abstract methods that must be implemented by its subclasses.

Trying to create an object using new Notification(...) causes a compiler error because an abstract class cannot be instantiated.

Schedulable is an interface because it defines a behaviour that different notification classes can implement. It allows SMS and email notifications to provide their own scheduling methods without forcing every notification type to be schedulable.
### Program Output
===== NOTIFICATION TEST =====
Channel: SMS | Recipient: 0241234567 | Message: Your examination timetable is now availa... | Cost: GHS 0.05
Failed: Invalid recipient for SMS
Channel: SMS | Recipient: 0551234567 | Message: Dear student, please be informed that th... | Cost: GHS 0.10
Channel: Email | Recipient: student@gmail.com | Message: Your assignment results are ready. | Cost: GHS 0.00
Failed: Invalid recipient for Email
Channel: App Push | Recipient: tok_123456789 | Message: Welcome to the student notification serv... | Cost: GHS 0.00
-----------------------------
Total Notification Cost: GHS 0.15

===== SCHEDULED NOTIFICATIONS =====
SMS scheduled for 2026-12-28 10:00 AM to 0241234567
SMS scheduled for 2026-12-28 10:00 AM to 0551234567
Email scheduled for 2026-12-28 10:00 AM to student@gmail.com
App notification scheduled for 2026-12-28 10:00 AM to tok_123456789

### How to run
Each question is stored in its own folder.

To compile all Java files in a question folder, use:

javac *.java

To run the test program, use the appropriate main class. For example:

java NotificationTest

AI Assistance
AI tools were used to provide guidance and explanations during the development of this assignment. The code was reviewed, tested and corrected during implementation.

Conclusion

This assignment helped demonstrate the practical application of encapsulation, inheritance, polymorphism and abstraction in Java programming.