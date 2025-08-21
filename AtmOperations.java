package ATM;
import java.util.Scanner;
public class AtmOperations {

	
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			CreateAccount c=new CreateAccount();
			while(true) {
				System.out.println("Welcome to the Union ATM \n Enter Your Input \n 1 for Admin login \n 2 for User Login  \n 3 for Exit");
				int choice=sc.nextInt();
				switch(choice) {
				case 1:
					System.out.println("Admin Login selected");
					System.out.println("Enter Your Pin");
					int enterPin=sc.nextInt();
					Admin a=new Admin(c);
					if(a.login(enterPin)) {
						System.out.println("Login Successful!");
						boolean admin=true;
						while(admin) {
							System.out.println("\n 1.View Accounts \n 2.Create Account \n 3.Delete Account \n 4.logout \n");
							int option=sc.nextInt();
							switch(option) {
							case 1:
								a.viewAllAccounts();
								break;
							case 2:
								c.createNewAccount();
								break;
							case 3:
								System.out.println("Please enter the User id ");
								int uid=sc.nextInt();
								a.deleteAccount(uid);
								break;
							case 4:
								admin=false;
								break;
							default :
								System.out.println("Enter the Valid option");
							}
						}
					}
					break;
				case 2:
					System.out.println("User login selected");
					System.out.println("Enter your User Id");
					int uid=sc.nextInt();
					System.out.println("Enter Your Pin");
					int pin=sc.nextInt();
					Transaction t=new Transaction(c);
					if(t.authencicateUser(uid, pin)) {
						System.out.println("Login Successful!");
						System.out.println("Welcome "+c.accs[uid-1].getUserName());
						boolean user=true;
						while(user) {
							System.out.println("\n 1.WithDraw \n 2.Deposit \n 3.Check Balance \n 4.logout \n");
							int opt=sc.nextInt();
							switch(opt) {
							case 1:
								System.out.println("Enter Amount to Withdraw");
								double amount =sc.nextDouble();
								if (t.isValidTransaction(amount)) {
									t.withdraw(uid, amount);
								}
								break;
							case 2:
								System.out.println("Enter amount to Deposit");
								double amnt =sc.nextDouble();
								if(t.isValidTransaction(amnt)) {
									t.Deposit(uid, amnt);
								}
								break;
							case 3:
								System.out.println("Account Balance is :"+ t.checkBalance(uid));
								break;
							case 4:
								System.out.println("Thank You for Using SBI");
								user=false;
								break;
							default:
								System.out.println("Invalid  choice Enter the correct choice");
							}
						}
					}
					break;
				case 3:
					System.out.println("Thank you for using SBI ATM.");
					return;
				default :
					System.out.println("Invalid input. Please enter a valid option.");
				}
			
					
			}
		}
}
			

	
