// import java.util.*;
// public class Functions {
//   public static int fact(int n){
//     if(n==0 || n==1){
//       return 1;}
//     else{
//       return n*fact(n-1);
//     }
//   }
//   public static void main(String args[]){
//     Scanner sc= new Scanner(System.in);
//     System.out.print("Enter a number to find factorial: ");
//     int n= sc.nextInt();
//     int factorial=fact(n);
//     System.out.println("The factorial of "+n+" is: "+factorial);
//     sc.close();
//   }
// }

//prime number function

import java.util.*;
public class Functions {
  public static boolean isPrime(int n){
    if(n<=1){
      return false;
    }
    for(int i=2;i<=Math.sqrt(n);i++){
      if(n%i==0){
        return false;
      }
    }
    return true;
  }
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a number to check prime: ");
    int n=sc.nextInt();
    boolean prime=isPrime(n);
    if(prime){
      System.out.println(n+" is a prime number.");
    }
    else{
      System.out.println(n+" is not a prime number.");
    }
    sc.close();
  }
}