# Al Ula Tour Booking System

A Java-based console management application designed to handle custom tourism registries and trip distribution flows using dynamic inheritance and file automation streams.

## 🚀 How it Works
The application parses live business rules and transaction tokens straight from an input file:
* **Command Dispatcher (`FINALP1.java`):** Processes dynamic transaction branches (`ADD_Customer`, `ADD_Tour`, `BOOKING`) using sequential file scanners.
* **Abstract Polymorphism:** Utilizes a core abstract `Tour` superclass branched into specialized `GroupTour` (bus transport) and `PrivateTour` (luxury transit) models.
* **Validation & Mapping:** Searches and binds customer accounts to open tour packages via custom indexing utilities, dynamically auto-generating booking numbers and updating reservation states.

## 💻 Sample Script Layout (`INPUT.txt`)
```text
ADD_Customer 101 Ahmed Ali 1995 0500000000 ahmed@mail.com
ADD_Tour PrivateTour 501 AlUla_Hegra 10 Open Luxury_SUV
BOOKING 501 101
Quit
