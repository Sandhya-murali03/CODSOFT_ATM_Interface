import java.util.*;
class ATM_interface{
	Scanner sc=new Scanner(System.in);
	int bal=0;
public static void main(String[]args){
ATM_interface atm=new ATM_interface();


while(true){
System.out.println("------------------------");
System.out.println("1. WITHDRAWAL MONEY");
System.out.println("2. DEPOSIT MONEY");
System.out.println("3. CHECK BALANCE");
System.out.println("4. EXIT");
System.out.println("------------------------");
System.out.print("Enter your input: ");
int op=atm.sc.nextInt();
switch(op){
	case 1:
		System.out.println("-----WITHDRAWAL-----");
		atm.withdraw();
		break;
	case 2:
		System.out.println("-----DEPOSIT-----");
		atm.deposit();
		break;
	case 3:
		System.out.println("-----CHECK BALANCE-----");
		atm.check();
		break;
	case 4:
		System.out.println("-----THANKS FOR COMING-----");
		return;
	default:
		System.out.println("Invalid Input");
		break;
}

}
}


void withdraw(){
	
	if(bal<=0){
	System.out.println("Please deposit some amount in your account");
	}
	else{
		System.out.print("Enter your Amount for Withdrawal: ");
		int amt=sc.nextInt();
		if(amt>bal){
			System.out.println("Insufficient Balance..");
		}else{
			bal-=amt;
			System.out.println("Your balance: "+bal);
		}
	}
}

void deposit(){
	System.out.println("Enter your Amount to deposit: ");
	int amt=sc.nextInt();
	bal+=amt;
	System.out.println("YOUR TOTAL AMOUNT: "+bal);
}
void check(){
	System.out.println("----BALANCE----");
	System.out.println("Your Balance Amount is: "+bal);
}
}