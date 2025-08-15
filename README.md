This Java console application manages personal information for students, instructors, and general individuals. It allows users to enter and validate data such as names, email addresses, social security numbers, and ages. The system can dynamically identify the oldest or youngest person and ensures data integrity through a centralized validation utility.

Features:

Add and store information for Person, Student, and Instructor entities.

Validate input for age, email, and SSN to prevent incorrect data.

Automatically identify the oldest or youngest person in the collection.

Display detailed information including full name, email domain, last four digits of SSN, and role-specific attributes like major or department.

Centralized utility class for consistent validation.

Getting Started:

Clone the repository to your local machine.

Compile all Java files in the Person package.

Run the main driver class:

java PersonDriver


Follow the prompts to enter personal information and view results.

Project Structure:

Person.java: Core class storing personal information and subclasses for Student and Instructor.

PersonDriver.java: Console application for creating and displaying Person objects with interactive prompts.

Static.java: Utility class with static methods for validating age, email, and SSN.

Usage:

Launch the application and choose whether to evaluate the oldest or youngest person.

Enter details as prompted for a new person.

View the list of all stored persons, along with their evaluated status and role-specific information.

Validation Rules:

Age must be 18 or older.

Email must contain a valid domain.

SSN must follow the XXX-XX-XXXX format.