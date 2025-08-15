

import java.util.function.Predicate;
import java.util.*;

public class Person {
    /*
     * Fields
     */
    private static long lastUsedId = 916421999;
    private long id;
    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private String ssn;
    private int age;

    /*
     * Static HashMap
     */
    public static Map<String, Predicate<Person>> predicates;
    private static int oldAge = Integer.MAX_VALUE;
    private static int youngAge = Integer.MIN_VALUE;

    static {
        predicates = new HashMap<>();
        predicates.put("oldest", person -> person.getAge() == oldAge);
        predicates.put("youngest", person -> person.getAge() == youngAge);
    }

    /**
     * Updates the static fields used by predicates
     * @param persons
     */
    public static void updateAgePredicates(Iterable<Person> persons) {
        int minAge = Integer.MAX_VALUE;
        int maxAge = Integer.MIN_VALUE;
        for (Person p : persons) {
            int age = p.getAge();
            if (age < minAge) {
                minAge = age;
            }
            if (age > maxAge) {
                maxAge = age;
            }
        }
        oldAge = maxAge;
        youngAge = minAge;
    }

    /*
     * Constructor
     */
    public Person(long id, String firstName, String middleName, String lastName,
                  String email, String ssn, int age) {
        this.id = ++lastUsedId;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.email = email;
        this.ssn = ssn;
        this.age = age;
    }

    /*
     * Getters and Setters for fields
     */
    public long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSsn() {
        return ssn;
    }

    public void setSsn(String ssn) {
        this.ssn = ssn;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    /*
     * Method to return name
     */
    @Override
    public String toString() {
        if (middleName == null || middleName.isEmpty()) {
            return "Name: " + firstName + " " + lastName;
        } else {
            return "Name: " + firstName + " " + middleName + " " + lastName;
        }
    }

    /*
     * Method to return the email domain
     */
    public String getEmailDomain(String email) {
        if (email == null || !email.contains("@")) {
            System.out.println("Invalid email address");
        }
        return email.substring(email.indexOf("@") + 1);
    }

    /*
     * Method to return the last four digits of SSN
     */
    public static void getLast4SSn(String ssn) {
        if (ssn == null || ssn.length() < 4) {
            System.out.println("Invalid SSN");
        }
    }

    public class Instructor extends Person {
        private String department;

        public Instructor(long id, String firstName, String middleName, String lastName,
                          String email, String ssn, int age) {
            super(id, firstName, middleName, lastName, email, ssn, age);
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }
    }

    public class Student extends Person {
        private String major;

        public Student(long id, String firstName, String middleName, String lastName,
                       String email, String ssn, int age) {
            super(id, firstName, middleName, lastName, email, ssn, age);
        }

        public String getMajor() {
            return major;
        }

        public void setMajor(String major) {
            this.major = major;
        }
    }
}
