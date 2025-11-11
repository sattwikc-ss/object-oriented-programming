import java.util.Scanner;
class Account {
    int accNo, balance;
    void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter account no.");
        this.accNo = sc.nextInt();
        System.out.println("enter balance");
        this.balance = sc.nextInt();
    }
    void display(){
        System.out.println("acc no:"+this.accNo);
        System.out.println("balace:"+this.balance);
    }
}
class Person extends Account{
    String name;
    int aadhaarNo;
    void input(){
        Scanner sc = new Scanner(System.in);
        super.input();
        System.out.println("enter name:");
        this.name = sc.nextLine();
        System.out.println("enter aadhaar:");
        this.aadhaarNo = sc.nextInt();
    }
    @Override
    void display(){
        System.out.println("acc no:"+this.accNo);
        System.out.println("balace:"+this.balance);
        System.out.println("enter name:"+this.name);
        System.out.println("enter aadhaar:"+this.aadhaarNo);
    }
}
public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account[] obj = new Person[3];
        for (int i = 0; i < 3; i++){
            obj[i] = new Person();
            System.out.println("Person"+(i+1)+":");
            obj[i].input();
        }
        for (int i = 0; i < 3; i++){
            obj[i] = new Person();
            System.out.println("Person"+(i+1)+":");
            obj[i].display();
        }
        sc.close();
    }
}
