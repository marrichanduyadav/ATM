package ATM;
import java.util.Scanner;

public class CreateAccount {
	
        Account accs[]=new Account[10];
		int idx=0;
		public void createNewAccount() {
			Account a=new Account();
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the Username");
			String username=sc.nextLine();
			System.out.println("Enter the Location");
			String location=sc.nextLine();
			System.out.println("Enter the Account Number");
			long accountNumber=sc.nextLong();
			System.out.println("Enter yor pin");
			int pin=sc.nextInt();
			a.setPin(pin);
			System.out.println("Enter your Balance");
			double balance=sc.nextDouble();
			a.setBalance(balance);
			Account ac=new Account(username,location,accountNumber,pin,balance);
			accs[idx]=ac;
			System.out.println(accs[idx]);
			System.out.println("Account is Created Successfully \nPlease remember the user id = "+a.getUid() +" for all future transactions");
			idx++;
			
			}
		public void viewAccount(int uid) {
			System.out.println(accs[uid-1]);
		}
		public int noOfAccounts() {
			return idx;
		}

	}




