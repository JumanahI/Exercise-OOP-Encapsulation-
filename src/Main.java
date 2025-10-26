import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("--------------------Account Class--------------------\n");
        Account account1=new Account();
        account1.setId("67439002000");
        account1.setName("Ahmed");
        account1.setBalance(9000);
        System.out.println(account1.toString());
        account1.credit(1000);
        System.out.println("Balance after credit 1000$ : "+account1.getBalance());
        account1.debit(200);
        System.out.println("Balance after debit 200$ :"+account1.getBalance());

        System.out.println("\n----------------------------------------\n");
        Account account2=new Account("83920200202","Ibrahim",10000);
        System.out.print(account2.toString());
        account1.credit(20);
        System.out.println("Balance after credit 20$ : "+account1.getBalance());
        account1.debit(20000);
        System.out.println("Balance after debit 200$ :"+account1.getBalance());

        System.out.println("\n----------------------------------------\n");
        Account account3=new Account("009876543","Jumanah",15000);
        System.out.println(account3.toString());
        //transfer
        System.out.println("transfer to account 1 500$\naccount 3 balance after transfer: "+account3.transferTo(account1,500));
        System.out.println("account 1 balance after account 3 transfer:"+account1.getBalance()+"\n");






        /*-----------------------------------------------------------------------------------------------*/
        System.out.println("--------------------Employee Class--------------------\n");
    //Class Employee
        Employee employee1 =new Employee();
        employee1.setId("10293847477");
        employee1.setName("Ahmed");
        employee1.setSalary(13000);
        System.out.println(employee1.toString());
        System.out.println("Annual salary: "+employee1.annualSalary());
        System.out.println("raised salary: "+employee1.raisedSalary(15));


        System.out.println("\n----------------------------------------\n");
        Employee employee2=new Employee("987653509","Ibrahim",15000);
        System.out.println(employee2.toString());
        System.out.println("Annual salary: "+employee2.annualSalary());
        System.out.println("raised salary: "+employee2.raisedSalary(15));


        System.out.println("\n----------------------------------------\n");
        Employee employee3=new Employee("10928466467","Jumanah",20000);
        System.out.println(employee3.toString());
        System.out.println("Annual salary: "+employee3.annualSalary());
        System.out.println("raised salary: "+employee3.raisedSalary(15));

    }
}