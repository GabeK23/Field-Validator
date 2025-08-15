

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.function.Predicate;

public class PersonDriver {
    /**
     * main method
     * @param args
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How should we evaluate? [Enter 'oldest' or 'youngest']");
        String evaluatorType = sc.nextLine().trim().toLowerCase();

        // Creates a polymorphic HashMap, key = person's id, value = person instance
        Map<Long, Person> personMap = new HashMap<>();
        
        Person person = createPerson(sc);
        personMap.put(person.getId(), person);
        
        Person.Student student = createStudent();
        personMap.put(student.getId(), student);
        
        Person.Instructor instructor = createInstructor();
        personMap.put(instructor.getId(), instructor);
        
        Person.updateAgePredicates(personMap.values());
        displayPersons(personMap, evaluatorType);
        
        sc.close();
    }

    /**
     * Prompts the user with questions to create a new person
     * @param sc Scanner object
     * @return A new Person instance
     */
    private static Person createPerson(Scanner sc) {
        System.out.println("Enter person's first name:");
        String firstName = sc.nextLine();
        
        System.out.println("Enter person's middle name:");
        String middleName = sc.nextLine();
        
        System.out.println("Enter person's last name:");
        String lastName = sc.nextLine();
        
        // Validates proper email format
        String email;
        while (true) {
            System.out.println("Enter person's email address:");
            email = sc.nextLine();
            if (Pattern.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$", email)) {
                break;
            } else {
                System.out.println("Invalid email address. Please try again.");
            }
        }

        // Validates proper SSN format
        String ssn;
        while (true) {
            System.out.println("Enter person's SSN in ###-##-#### format:");
            ssn = sc.nextLine();
            if (Pattern.matches("^\\d{3}-\\d{2}-\\d{4}$", ssn)) {
                break;
            } else {
                System.out.println("Invalid SSN. Please try again.");
            }
        }

        // Validates proper age format
        int age;
        while (true) {
            System.out.println("Enter person's age:");
            if (sc.hasNextInt()) {
                age = sc.nextInt();
                sc.nextLine(); // Consume newline
                if (age > 16) {
                    break;
                } else {
                    System.out.println("Age must be greater than 16.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid integer for age.");
                sc.next(); // Consume invalid input
            }
        }
        return new Person(0, firstName, middleName, lastName, email, ssn, age);
    }

    /**
     * Creates a student with predefined values
     * @return A new Student instance
     */
    private static Person.Student createStudent() {
        Person dummy = new Person(0, "", "", "", "dummy@dummy.com", "000-00-0000", 18);
        Person.Student student = dummy.new Student(0, "Jane", "Marie", "Doe", "jane.doe@gmail.com", "111-22-4444", 25);
        student.setMajor("Computer Science");
        return student;
    }

    /**
     * Creates an instructor with predefined values
     * @return A new Instructor instance
     */
    private static Person.Instructor createInstructor() {
        Person dummy = new Person(0, "", "", "", "dummy@dummy.com", "000-00-0000", 18);
        Person.Instructor instructor = dummy.new Instructor(0, "Chia", "C.", "Chien", "chia.chien@gmail.com", "111-22-5555", 30);
        instructor.setDepartment("Math/Science");
        return instructor;
    }

    /**
     * Displays details for each Person in the map, prints the id, full name, email domain,
     * last 4 digits of the SSN, and major/department
     * @param personMap The map containing Person instances
     * @param evaluatorType The evaluation type (oldest/youngest)
     */
    private static void displayPersons(Map<Long, Person> personMap, String evaluatorType) {
        for (Person p : personMap.values()) {
            System.out.println(p.getId());
            
            String type = (p instanceof Person.Student) ? "Student" : (p instanceof Person.Instructor) ? "Instructor" : "Person";
            System.out.println(p.toString() + " (" + type + ")");
            
            System.out.println(p.getEmailDomain(p.getEmail()));
            System.out.println(p.getSsn().substring(p.getSsn().length() - 4));
            
            Predicate<Person> evaluator = Person.predicates.get(evaluatorType);
            boolean evaluation = (evaluator != null) ? evaluator.test(p) : false;
            System.out.println(evaluatorType + ": " + evaluation);
            
            if (p instanceof Person.Student) {
                System.out.println(((Person.Student) p).getMajor());
            } else if (p instanceof Person.Instructor) {
                System.out.println(((Person.Instructor) p).getDepartment());
            }
            System.out.println();
        }
    }
}
