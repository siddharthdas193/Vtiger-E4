package Practice1;

import GenericUtllity.JavaUtility;

public class Practiceing_JavaMethods {

	public static void main(String[] args) {
	
		JavaUtility jutil = new  JavaUtility();
		
		String value = jutil.getCalenderDetails("dd-MM-YYYY");
		
		System.out.println(value);
		
		String value1 = jutil.getCalenderDetails("dd-MM-YYYY hh:mm:ss");
		
		System.out.println(value1);
		
		int value2 = jutil.gernerateRandomNumbers(10000);
		
		System.out.println(value2);
		
		int value3 = jutil.gernerateRandomNumbers(10000);
		
		System.out.println(value3);

	}

}
