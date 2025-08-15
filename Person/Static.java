

public class Static {

	/*
	 * Checks if the user has a valid age
	 */
	
	public static void checkAge(int age) {
		if (age < 18) {
			System.out.println("Invalid Age, must be 18 or older");
		}
	}
	
	/*
	 * Checks if the user has a email address
	 */
	
	public static void checkEmail(String email) {
		if(email == null || !email.contains("@")) {
			System.out.println("Invalid email, Try differnt a doamin");
		}
	}
	
	/*
	 * Checks if the user entered a valid SSN
	 */
	
	public static void checkSsn(String ssn) {
		if(ssn == null || ssn.length() != 11) {
			System.out.println("Invalid SSN, too short or not in a valid format XXX-XX-XXXX");
		}
	}
}
