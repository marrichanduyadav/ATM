package ATM;
import java.util.Scanner;

public class Account {




	private static int c=1;
	private int uid;
	private String username;
    private String location;
    private long accountNumber;
    private int pin;
    private double balance;
    
    Scanner sc=new Scanner(System.in);
    
    public Account(String username, String location,long accountNumber,int pin,double balance) {
    	this.username=username;
    	this.location=location;
    	this.accountNumber=accountNumber;
    	setPin(pin);
    	setBalance(balance);
    	this.uid=c;
    	c++;
    } 
    public Account() {}
    public int getUid() {
    	return uid;
    }
    public String getUserName() {
    	return username;
    }
    public String getLocation() {
    	return location;
    }
    public long getAccountNumber() {
    	return accountNumber;
    }
    public int getPin() {
    	return pin;
    }
    
    public void setPin(int pin) {
    	if(pin>=1000) {
    		this.pin=pin;
    	}
    	else {
    		System.out.println("Enter a 4 digit pin");
    		pin=sc.nextInt();
    		setPin(pin);
    	}
    }
    public double getBalance() {
    	return balance;
    }
    public void setBalance(double balance) {
    	if ((balance%100)==0)
    		this.balance=balance;
    	else {
    		System.out.println("Enter the Valid Amount multiples of 100");
    		balance=sc.nextDouble();
    		setBalance(balance);
    	}
    }
    
    
    public String toString() {
		return "User id is: "+getUid()+"\n"+"User Name is: "+getUserName()+"\n"+"Location is: "+getLocation()+"\n"+"Account Number is :"+getAccountNumber()+ "\n"+"Account Balance is :"+getBalance();
    	
    }
    

}



