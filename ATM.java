import java.util.*;
public class ATM{
	private double balance=10000;
	 Scanner s=new Scanner(System.in);
	public void showMenu(){
		boolean quit=false;
		while(!quit){
			System.out.println("\nATM Menu\n1.Withdraw\n2.Deposit\n3.View Balance\n4.Exit");
			System.out.println("Enter your choice: ");
			int choice=s.nextInt();
			switch (choice) {
				case 1 -> withdraw();
				case 2 -> deposit();
				case 3 -> checkBalance();
				case 4 -> {
                                    quit=true;
                                    System.out.println("Thank you for visiting");
                        }
				default -> System.out.println("Invalid choice .Please try again.");
			}
		}
	}
	public void withdraw(){
		System.out.println("Enter amount to withdraw");
		int amount=s.nextInt();
		if(amount>0&&balance>=amount){
			balance-=amount;
			System.out.println("Withdraw successful. New Balance is: "+balance);
		}
		else{
			System.out.println("Invalid amount or Insufficient balance");
		}
	}
	public void deposit(){
		System.out.println("Enter amount to deposit");
		int amountdeposit=s.nextInt();
		if(amountdeposit>0){
			balance+=amountdeposit;
			System.out.println("Deposit successful.New Balance is: "+balance);
		}
		else {
			System.out.println("Invalid amount");
		}
	}
	public void checkBalance(){
		System.out.println("Your balance is : "+balance);
	}
	public static void main(String[] args){
		ATM a=new ATM();
		a.showMenu();
	}
}