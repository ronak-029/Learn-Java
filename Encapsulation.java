public class Encapsulation {
    public static void main(String[]args){
        bankAccount ba = new bankAccount();
        ba.deposit(1000);
        ba.withdraw(100); 
        System.out.println(ba.getbalance());
    }
}

class bankAccount{
    private double balance;


    public void deposit(int amount){
        balance += amount;
    }

    public void withdraw(int amount){
        balance -= amount;
    }

    public double getbalance(){
        return balance;
    }
}
