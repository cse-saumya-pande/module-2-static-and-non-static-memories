class Student 
{
	int id;
	String name;
	String mailID;
	long contactNumber;
	static String city;
	static String state;
	static String country;

	/*static {
		//this will make every single objects variables default value
		city = "Phagwara";
		state = "Punjab";
		country = "India";
	}*/

	//parametrized constructor, This holds the current running obj's address
	Student(int id, String name, String mailID, Long contactNumber){
		this->id = id;
		this->name = name;
		this->mailID = mailID;
		this->contactNumber = contactNumber;
	}

	public void displayStudentDetails()
	{
		System.out.println("-----------STUDENT DETAILS-------------");
		System.out.println("---------------------------------------");
		System.out.println("ID : " + id);
		System.out.println("NAME : " + name);
		System.out.println("MAIL ID : " + mailID);
		System.out.println("CONTACT NUMBER : " + contactNumber);
		System.out.println("CITY : " + city);
		System.out.println("STATE : " + state);
		System.out.println("country : " + country);
		System.out.println();
	}
}