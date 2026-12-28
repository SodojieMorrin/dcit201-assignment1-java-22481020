# dcit201-assignment1-java-22481020# DCIT 201 Assignment 1

Name: Sodojie Morrin Damekie
Student ID: 22481020
Repository: https://github.com/SodojieMorrin/dcit201-assignment1-java-22481020

## Question 1: Encapsulation

How to run (inside q1-encapsulation):

    javac *.java
    java WalletTest

Output:

Deposit 8000: true
Deposit -50: false
Wrong PIN: false
Withdraw 500: true
Transfer 300: true
Transfer to self: false
Transfer to null: false
Over balance: false
Over daily limit: false
Wrong old PIN: false
Short new PIN: false
Change PIN: true
Ama transactions: 3
Caught: Invalid phone number
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (055****543): GHS 300.00



Answer:

There is no setBalance() because the balance could be changed without any checks. Money should only change through methods like deposit and withdraw, which check the rules first.
There is no getPin() because someone could read the PIN and use it to withdraw the money.
If balance were public, anyone could change it directly, for example ama.balance = 1000000;. Ama would appear to have money she never deposited.

## Question 2: Inheritance

How to run (inside q2-inheritance):

    javac *.java
    java VehicleTest

Output:


Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 21.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GT-1357-25 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 90.00


Class hierarchy:


Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus


Compiler error:


Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error


Explanation: getRegistrationNumber() is final in Vehicle, so Taxi and other subclasses cannot override it.

## Question 3: Polymorphism

How to run (inside q3-polymorphism):

    javac *.java
    java PayrollTest

Output:


S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Boateng | Hourly | GHS 3500.00
C003 | Efua Asante | Commission | GHS 2500.00
I004 | Kwame Mensah | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Bonus (10%): GHS 400.00
Bonus (15%): GHS 600.00
Akosua Owusu is on a fixed amount.
Yaw Boateng worked 170.0 hours.
Efua Asante sold GHS 20000.0.
Kwame Mensah is on a fixed amount.


Answer: The two overloaded calculateBonus methods show compile-time polymorphism. The overridden calculatePay() and getRole() methods show run-time polymorphism. Each employee prints the correct role because Java uses the actual object's method at run time, even though the array type is Employee[].

## Question 4: Abstraction

How to run (inside q4-abstraction):

    javac *.java
    java NotificationTest

Output:


SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
Email to ama@st.ug.edu.gh: Your results are ready. (GHS 0.00)
Push to tok_abc12345: Library closes at 9pm today. (GHS 0.00)
FAILED: invalid recipient 12345
SMS to 0559876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-05 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-05 09:00
SMS to 0559876543 scheduled for 2027-01-05 09:00


Compiler error:


NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
Notification n = new Notification("a", "b");
             ^
1 error


Answer: Notification is abstract, so it cannot be created directly. It is an abstract class because all notifications share fields and the send() method. Schedulable is an interface because it is an extra ability that only SMS and email have.