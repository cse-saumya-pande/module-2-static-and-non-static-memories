
/*
1. create student
2. insert student (just values)
3. read student
4. update a student 
5. delete a student
*/ 
class Cirud
{	
	public static Student s;

	public void create()
	{
		s = new Student();
		System.out.println("New entry created successfully!!");
		System.out.println();
	}

	public void read()
	{
		if(s == null){
			System.out.println("No record found. Create a user first!!");
			return;
		}
		System.out.println("-----------STUDENT DETAILS-------------");
		System.out.println("---------------------------------------");
		System.out.println("ID : " + s.id);
		System.out.println("NAME : " + s.name);
		System.out.println("MAIL ID : " + s.mailID);
		System.out.println("CONTACT NUMBER : " + s.contactNumber);
		System.out.println("CITY : " + Student.city);
		System.out.println("STATE : " + Student.state);
		System.out.println("country : " + Student.country);
		System.out.println();
	}

	public void insert(int id, String name, String mailID, Long contact, String city, String state, String country)
	{
		if(s == null){
			System.out.println("No record found. Create a user first!!");
			return;
		}
		s.id = id;
		s.name = name;
		s.mailID = mailID;
		s.contactNumber = contact;
		Student.country = country;
		Student.city = city;
		Student.state = state;

		System.out.println("Data inserted successfully!!");
		System.out.println();
	}

	public void update(int id, String name, String mailID, Long contact, String city, String state, String country)
	{
		if(s == null){
			System.out.println("No record found. Create a user first!!");
			return;
		}

		if(id!=0){
			s.id = id;
			System.out.println("ID Updated");
		}
		
		if(name!=null){
			s.name = name;
			System.out.println("Name updated");
		}
		
		if(mailID!=null){
			s.mailID = mailID;
			System.out.println("Mail ID updated");
		}
		
		if(contact!=0l){
			s.contactNumber = contact;
			System.out.println("Contact updated");
		}

		if(city != null){
			Student.city = city;
			System.out.println("City updated");
		}

		if(state != null){
			Student.state = state;
			System.out.println("State updated");
		}
		if(country != null){
			Student.country = country;
			System.out.println("Country updated");
		}
		
	}

	public void delete()
	{
		if(s == null){
			System.out.println("No record found. Create a user first!!");
			return;
		}
		
		s = null;
		System.out.println("Student deleted!!");
		System.out.println();
	}
}