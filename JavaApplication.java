import java.util.Scanner;

class JavaApplication
{
	public static void execution()
	{
		// Student.city = "Jalandhar";
		// Student.state = "Punjab";
		// Student.country = " India";

		// Student st1 = new Student();
		// st1.id = 1;
		// st1.name = "samnoch";
		// st1.mailID = "samnoch@email.com";
		// st1.contactNumber = 9876543210l;
		// st1.displayStudentDetails();

		// Student st2 = new Student();
		// st2.id = 2;
		// st2.name = "grmoit";
		// st2.mailID = "gromit@email.com";
		// st2.contactNumber = 9876543211l;
		// st2.displayStudentDetails();

		// System.out.println(Members.sv);
		// Members.sm();

		// Members members = new Members();

		// System.out.println(members.nsv);
		// members.nsm();

		Scanner sc = new Scanner(System.in);
		System.out.println("==================enter you choice accordingly!!================");
		System.out.println("1. Create");
		System.out.println("2. Insert");
		System.out.println("3. Read");
		System.out.println("4. Update");
		System.out.println("5. Delete");
		System.out.println("6. Exit");
		System.out.println("=================================================================");
		Cirud c = new Cirud();
		boolean condition = true;

		do{
			System.out.print("enter choice : ");
			int choice = sc.nextInt();
			switch(choice)
			{
				case 1:{
					c.create();
				} break;
				case 2:{
					System.out.print("Insert ID: ");
					int id = sc.nextInt(); 
					System.out.print("Insert Name: ");
					String name = sc.next();
					System.out.print("Insert MailID: ");
					String mailID = sc.next();
					System.out.print("Insert contact: ");
					Long contact = sc.nextLong(); 
					System.out.print("Insert city: ");
					String city = sc.next();
					System.out.print("Insert state: ");
					String state = sc.next();
					System.out.print("Insert country: ");
					String country = sc.next();
					c.insert(id, name, mailID, contact, city, state, country);

				}break;

				case 3:{
					c.read();
				}break;

				case 4:{
						System.out.println("==================enter the following to insert!!================");
						System.out.println("1. ID");
						System.out.println("2. Name");
						System.out.println("3. MailID");
						System.out.println("4. Contact");
						System.out.println("5. City");
						System.out.println("6. State");
						System.out.println("7. Country");
						System.out.println("8. Exit");
					boolean f = true;
					do{
						System.out.print("Enter your choice : ");
						int choiceUpdate = sc.nextInt();

						switch(choiceUpdate){
						case 1:{
							System.out.print("Insert ID: ");
							int id = sc.nextInt(); 
							c.update(id, null, null, 0l, null, null, null);
						}break;
						case 2:{
							System.out.print("Insert Name: ");
							String name = sc.next();
							c.update(0, name, null, 0l, null, null, null);
						}break;
						case 3:{
							System.out.print("Insert MailID: ");
							String mailID = sc.next();
							c.update(0, null, mailID, 0l, null, null, null);
						}break;
						case 4:{
							System.out.print("Insert contact: ");
							Long contact = sc.nextLong(); 
							c.update(0, null, null, contact, null, null, null);
						}break;
						case 5:{
							System.out.print("Insert city: ");
							String city = sc.next();
							c.update(0, null, null, 0l, city, null, null);
						}break;
						case 6:{
							System.out.print("Insert state: ");
							String state = sc.next();
							c.update(0, null, null, 0l, null, state, null);
						}break;
						case 7:{
							System.out.print("Insert country: ");
							String country = sc.next();
							c.update(0, null, null, 0l, null, null,country);
						}break;
						case 8:{
							f = false;
							System.out.println("Exiting the insert field");
							break;
						}
						default: System.out.println("Enter a valid choice");
						} 
					}while(f);
					
				}break;

			case 5:{
				c.delete();
			}break;

			case 6:{
				System.out.println("=======================Exiting the system==========================");
				condition = false;
			}break;

			default: System.out.println("Enter a valid choice !!");
			}
		}while(condition);
	}
}