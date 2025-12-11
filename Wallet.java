package JAVAPROJECT;

public class Wallet {
 static String provideName = "Payment";
 static double maxTopUpLimit = 50000.0;

 private String walletId;
 private String owner;
 private double balance;
 
 public Wallet() {
  this.walletId = "unknown";
  this.owner ="unknown";
  this.balance =0;
 }
 public Wallet(String walletId,String owner,double balance) {
  this.walletId = walletId;
  this.owner = owner;
  this.balance = balance;
 }
 public void display() {
  System.out.println("walletid" + this.walletId);
  System.out.println("owner" + this.owner);
  System.out.println("balance" + this.balance);
 }
 public void addMoney(double amount) {
  balance +=amount;
 }
 double addMoney(double amount,double cashback) {
  balance +=(amount + cashback);
  return balance;
 }
    public  String compareBalance(Wallet other) {
  if(this.balance > other.balance) 
   return this.walletId;
  else if(other.balance > this.balance)
   return other.walletId;
  else
   return "Both wallets have equal balance";
 }
 public static int countAboutLimit(Wallet [] wallets) {
  int count = 0;
  for(Wallet w : wallets) {
   if( w.balance > maxTopUpLimit)
    count++;
  }
  return count;
 }

}