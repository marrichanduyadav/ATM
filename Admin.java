package ATM;

public class Admin {
		
		CreateAccount c;
		private static final int adminPin= 1234;
		public Admin(CreateAccount c) {
	        this.c = c;
	    }
		public boolean login(int enteredPin) {
	        if(adminPin==enteredPin) {
	        	return true;
	        }
	        System.out.println("Wrong pin please login again");
	        return false;
	    }
		public void viewAllAccounts() {
		    if (c.noOfAccounts() == 0) {
		        System.out.println("No accounts available.");
		        return;
		    }

		    for (int i = 0; i < c.noOfAccounts(); i++) {
		        if (c.accs[i] != null) {
		            System.out.println(c.accs[i]);
		        }
		    }
		}

		  public void deleteAccount(int uid) {
			    boolean found = false;
			    for (int i = 0; i < c.idx; i++) {
			        if (c.accs[i].getUid() == uid) {
			            for (int j = i; j < c.idx - 1; j++) {
			                c.accs[j] = c.accs[j + 1];
			            }
			            c.accs[c.idx - 1] = null;
			            c.idx--;
			            found = true;
			            System.out.println("Account deleted successfully.");
			            break;
			        }
			    }
			    if (!found) {
			        System.out.println("Account not found.");
			    }
			}

	}



