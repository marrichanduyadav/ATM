package ATM;

public class Transaction {
		Account a=new Account();
		CreateAccount acc;
		public Transaction(CreateAccount acc) {
			this.acc=acc;
		}
		public boolean authencicateUser(int uid,int pin) {
			if(acc.noOfAccounts()<=uid) {
				System.out.println("No Account found");
				return false;
			}
			if(acc.accs[uid-1].getPin()==pin) {
				return true;
			}
			System.out.println("Wrong pin please login again");
			return false;
		}
		public boolean isValidTransaction(double amount) {
			if (amount%100==0) {
				return true;
			}
			else {
				System.out.println("Enter the multiples of 100 ");
				return false;
			}
		}
		public void withdraw(int uid,double amount) {
			double d=acc.accs[uid-1].getBalance();
			if(d>=amount) {
				acc.accs[uid-1].setBalance(d-amount);
				System.out.println("Amount Withdrawed Successfully");
				
			}
			else {
				System.out.println("Insufficient funds in Your Account");
				
			}
		}
		public void Deposit(int uid,double amount) {
			double d=acc.accs[uid-1].getBalance();
			acc.accs[uid-1].setBalance(d+amount);
			System.out.println("Amount Deposited Successfully");
			
		}
		public double checkBalance(int uid) {
			return acc.accs[uid-1].getBalance();
		}
	}


