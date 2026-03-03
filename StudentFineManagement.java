package StudentFineManagement;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class StudentFineManagement {
   static ArrayList<String>users=new ArrayList<>();
   static ArrayList<String>payment=new ArrayList<>();
   static ArrayList<String>students=new ArrayList<>();
     public static void main(String[]args) {
    	  Scanner sc=new Scanner(System.in);
    	  while(true) {
     System.out.println("1.login 2.register");
     int choice=sc.nextInt();
     switch(choice) {
     case 1:
    	 login();
    	 break;
     case 2:
    	 register();
    	 break;
     default:
        System.exit(0);
     }
    	  }
     }	 
     public static void login() {
    	 Scanner sc=new Scanner(System.in);
    	 System.out.println("Enter email id:");
    	 String email=sc.nextLine();
    	 System.out.println("Enter password");
    	 String password=sc.nextLine();
    	 for(String u:users) {
    		 String[]data=u.split(",");
    		 if(data[2].equals(email) && data[3].equals(password)) {
    			 System.out.println("Login successfully!");
    			 
    			 if(data[4].equals("Admin")) {
    				 adminmenu();
    				 
    			 }
    			 else if(data[4].equals("Cashier")) {
    				 Cashiermenu();
    				 
    			 }
    			 else {
    				 studentmenu(data[0]);
    			 }
    			return;
    		 }
    	 }
    	
    	   System.out.println("Invalid credentials");
     }
     public static void register() {
    	 Scanner sc=new Scanner(System.in);
    	 System.out.println("Enter your name:");
    	String name=sc.nextLine();
    	 System.out.println("Enter your email:");
     	String email=sc.nextLine();
     	 System.out.println("Enter your password:");
     	String password=sc.nextLine();
     	 System.out.println("Enter your Role:");
     	String Role=sc.nextLine();
     	int id=users.size()+1;
     	users.add(id+","+name+","+email+","+password+","+Role);
     	System.out.println("Registered successfully!");
     }
     public static void adminmenu() {
    	 Scanner sc=new Scanner(System.in);
    	 while(true) {
    	 System.out.println("1.view all student payments 2.Filter payment by fine type 3.filter payment by student 4.filter payment by date 5.filter specific fine type within data range 6.add payment 7.update payment 8.Delete payment 9.Logout");
    	 int choice=sc.nextInt();
    	 switch(choice) {
    	 case 1:
    		 viewallstudentpayments();
    		 break;
    	 case 2:
    		 filterpaymentbyfinetype();
    		 break;
    	 case 3:
    		  filterpaymentbystudent();
    		  break;
    	 case 4:
    		 filterpaymentbydate();
    		 break;
    	 case 5:
    		 filterbydaterange();
    		 break;
    	 case 6:
    		 addpayment();
    		 break;
    	 case 7:
    		 updatepayment();
    		 break;
    	 case 8:
    		 deletepayment();
    		 break;
    	 case 9:
    		 System.out.println("Logging out...");
    		 return;
    	default:
    		System.out.println("Enter correct choice");
    	 }
    	 }
     }
     public static void Cashiermenu() {
    	 Scanner sc=new Scanner(System.in);
    	 while(true) {
    	 System.out.println("1.add payment 2.update payment 3.Delete payment 4.Logout");
    	 int choice=sc.nextInt();
    	 switch(choice) {
    	 case 1:
    		 addpayment();
    		 break;
    	 case 2:
    		 updatepayment();
    		 break;
    	 case 3:
    		 deletepayment();
    		  break;
    	 case 4:
    		 System.out.println("Logging out...");
    		 return;
    	default:
    		System.out.println("Enter correct choice");
    	 }
    	 }
     }
     public static void studentmenu(String studentid) {
    	 Scanner sc=new Scanner(System.in);
    	 System.out.println("Enter your name: ");
    	 String name=sc.nextLine();
    	 System.out.println("Enter your age: ");
    	 String age=sc.nextLine();
    	 System.out.println("Enter your rollno: ");
    	 String rollno=sc.nextLine();
    	 students.add(name+","+age+","+rollno);
    	 System.out.println("1.view profile 2.Edit profile 3.Logout ");
    	 int choice=sc.nextInt();
    	 switch(choice) {
    	 case 1:
    		 viewprofile();
    		 break;
    	 case 2:
    		 Editprofile();
    		 break;
    	 case 3:
    		 System.out.println("Logging out...");
    		 return;
    	 default:
    		 System.out.println("Enter correct choice");
    	 }
     }
  public static void addpayment() {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("enter student id");
	  String id=sc.nextLine();
	  System.out.println("enter student name");
	  String name=sc.nextLine();
	  System.out.println("enter student Fine type");
	  String finetype=sc.nextLine();
	  System.out.println("enter paymentid");
	  String paymentid=sc.nextLine();
	  System.out.println("enter date");
	  String date=sc.nextLine();
	  System.out.println("enter Amount");
	   String amount=sc.nextLine();
	   payment.add(paymentid+","+id+","+name+","+finetype+","+amount+","+date);
	   System.out.println("Successfully payment added!!");
  }
  public static void updatepayment() {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("enter student id");
	  String id=sc.nextLine();
	  System.out.println("enter paymentid");
	  String paymentid=sc.nextLine();
	  for(int i=0;i<payment.size();i++) {
		  String pay=payment.get(i);
		  String[]data=pay.split(",");
		  if(data[0].equals(paymentid) && data[1].equals(id)) {
			  System.out.println("Enter amount");
			  String updateamount=sc.nextLine();
			  data[4]=updateamount;
			  String updatedrecord=String.join(",", data);
			  payment.set(i,updatedrecord);
			  System.out.println("Updated Successfully!!");
		  }
		  
	  }
  }
  public static void deletepayment() {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("enter student id");
	  String id=sc.nextLine();
	  System.out.println("enter paymentid");
	  String paymentid=sc.nextLine();
	  //int found=0;
	  for(int i=0;i<payment.size();i++) {
		  String pay=payment.get(i);
		  String[]data=pay.split(",");
		  if(data[0].equals(paymentid) && data[1].equals(id)) {
			 // found=1;
			  payment.remove(i);
			  System.out.println("Removed successfully!!");
			  return;
		  }
		  
	  }
	  System.out.println("Payment not found");
  }
  public static void viewallstudentpayments() {
	 for(String p:payment) {
		 System.out.println(p);
	 }
  }
  public static void  filterpaymentbyfinetype() {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter fine type");
	  String finetype=sc.nextLine();
	  for(String p:payment) {
		  String[]data=p.split(",");
		  if(data[3].equals(finetype)) {
			  System.out.println(p);
			  return;
		  }
	  }
	    System.out.println("Record not found");
  }
  public static void  filterpaymentbystudent() {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter studentid");
	  String sid=sc.nextLine();
	  for(String p:payment) {
		  String[]data=p.split(",");
		  if(data[1].equals(sid)) {
			  System.out.println(p);
			  return;
		  }
	  }
	  System.out.println("student not found");
  }

  public static void  filterpaymentbydate() {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter date");
	  String date=sc.nextLine();
	  int found=0;
	  for(String p:payment) {
		  String[]data=p.split(",");
		  if(data[5].equals(date)) {
			  System.out.println(p);
			  found++;
		  }
	  }
	  if(found==0)
	    System.out.println("student not found");
  }
  public static void   filterbydaterange(){
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter start date");
	  String startdate=sc.nextLine();
	  System.out.println("Enter end date");
	  String enddate=sc.nextLine();
	  LocalDate stdate=LocalDate.parse(startdate);
	  LocalDate endate=LocalDate.parse(enddate);
	  int found=0;
	  for(String p:payment) {
		  String[]data=p.split(",");
		  LocalDate checkdate=LocalDate.parse(data[5]);
		  if((checkdate.isEqual(stdate) || checkdate.isAfter(stdate)) &&(checkdate.isEqual(endate) || checkdate.isBefore(endate)) )
		  {
			  System.out.println(p);
			  found++;
		  }
	  }
	  if(found==0) {
		  System.out.println("No payment is found in this date range");
	  }
  }
public static void  viewprofile() {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter student name");
	  String stname=sc.nextLine();
	  int found=0;
	  for(String s:students ) {
		  String[]data=s.split(",");
		  if(data[0].equals(stname)) {
			  found++;
			  System.out.println(s);
		  }
	  }
	  if(found==0)
	     System.out.println("Student account not found!!");
}
public static void Editprofile() {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter student name");
	String stuname=sc.nextLine();
	int found=0;
	for(int i=0;i<students.size();i++) {
		String student=students.get(i);
		String[]data=student.split(",");
		if(stuname.equals(data[0])) {
			found++;
			System.out.println("Enter age to update");
			String updage=sc.nextLine();
			data[1]=updage;
			String updated=String.join(",", data);
			students.set(i, updated);
			System.out.println("Age updated successfully!!");
		}
	}
	if(found==0) {
		System.out.println("No student record matched!!");
	}
}
}
