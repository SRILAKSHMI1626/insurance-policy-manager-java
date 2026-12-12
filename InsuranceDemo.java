package InsuranceDemo;
import java.util.*;
class InsurancePolicy{
	private String customerName;
	private String policytype;
	private double policyamount;
	private double approvedamount;
	private String policystatus;
	InsurancePolicy(String name,String type,double amount){
		this.customerName=name;
		this.policytype=type;
		this.policyamount=amount;
		this.approvedamount=0;
		this.policystatus="pending";
	}
		
		InsurancePolicy(String name, String type, double amount,double approved,String status){
			this.customerName=name;
			this.policytype=type;
			this.policyamount=amount;
			this.approvedamount=approved;
			this.policystatus=status;
		}
	
	
	void UpdateApprovedAmount(double amount) {
		if(amount>=0&& amount<=policyamount){
		approvedamount=amount;
		System.out.println("Approved amount updated");
		}else {
			System.out.println("Invalied approved");
		}
			
			
		}
	
	void UpfatePolicyStatus(String status) {
		if(status!=null && !status.trim().isEmpty()) {
			policystatus=status;
			System.out.println("Policystatus updated");
			
		}
		else {
			System.out.println("Invalied status");
		}
	}
	void displaySummery() {
		System.out.println("\n Policy Summery");
		System.out.println("customer:"+customerName);
		System.out.println("type:"+policytype);
		System.out.println("amount:"+policyamount);
		System.out.println("approved:"+approvedamount);
		System.out.println("status:"+policystatus);
		
	}

	public void updatePolicyStatus(String status) {
		// TODO Auto-generated method stub
		
	}
	}


public class InsuranceDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter customerName:");
		String name=sc.nextLine();
		
		System.out.println("enetr policy type: ");
		String type=sc.nextLine();
		
		System.out.println("enetr policy amount:");
		if(!sc.hasNextDouble()) {
			System.out.println("Invalied policu");
			sc.close();
			return;
			
		}
		double amount=sc.nextDouble();
		sc.nextLine();
		
		if(name.trim().isEmpty()||type.trim().isEmpty()||amount<=0) {
			System.out.println("Invalid policydetails");
			sc.close();
			return;
		}
		InsurancePolicy obj=new InsurancePolicy(name,type,amount);
		System.out.println("policy profile");
		while(true) {
			System.out.println("\n--- Menu ---");
            System.out.println("1. Update Approved Amount");
            System.out.println("2. Change Policy Status");
            System.out.println("3. View Summary");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            
            if(!sc.hasNextInt()) {
            	System.out.println("Enetr a valid choice");
            	sc.nextLine();
            	continue;
            }
            int choice=sc.nextInt();
            sc.nextLine();
            switch(choice) {
            case 1:
            	System.out.println("Enetr approved amount:");
            	if (sc.hasNextDouble()) {
                    double approved = sc.nextDouble();
                    sc.nextLine();
                    obj.UpdateApprovedAmount(approved);
                } else {
                    System.out.println("Invalid amount");
                    sc.nextLine();
                }
                break;
            case 2:
                System.out.print("Enter Policy Status: ");
                String status = sc.nextLine();
                obj.updatePolicyStatus(status);
                break;

            case 3:
                obj.displaySummery();
                break;

            case 4:
                System.out.println("Program Exited");
                sc.close();
                return;

            default:
                System.out.println("Invalid choice");
            	
            }
			
		}
		
		
		

	}

}
