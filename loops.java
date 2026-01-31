// public class loops{
//   public static void main(String args[]){
//     for(int i=0;i<10;i++){
//       System.out.println(i);
//     }
//   }
// }

// sum of n natural numbers
// import java.util.*;
// public class loops{
//   public static void main(String args[]){
//     Scanner sc= new Scanner(System.in);
//     int n=sc.nextInt();
//     int sum=0;
//     for(int i=1;i<=n;i++){
//       sum=sum+i;
//     }
//     System.out.println(sum);
//     sc.close();
//   }
// }
// print table of a number
import java.util.*;
public class loops{
  public static void main(String args[]){
    Scanner sc= new Scanner(System.in);
    System.out.print("enter the table number:");
    int n=sc.nextInt();
    for(int i=n;i<=n*10;i=i+n){
      System.out.println(i);
    }
    sc.close();
  }
}