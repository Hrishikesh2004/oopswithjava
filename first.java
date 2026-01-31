// class first{
//   public static void main(String args[]){
//     for(int i=0;i<4;i++){
//       for(int j=0;j<=i;j++){
//         System.out.print("*");
//       }

//     System.out.print("\n");}
//   }
// }

// public class first{
//   public static void main(String args[]){
//      System.out.print("Hello World");}
//   }

// public class first{
//   public static void main(String args[]){


//     int a=10;
//     float b=20.5f;
//     double d=6.76;
//     System.out.println(a);
//     System.out.println(b);
//     System.out.println(d);
//     System.out.println("the number is "+a+" "+b+" "+d);
//   }
// }
// public class first{
//   public static void main(String args[]){

// int r=5;
// float pi=3.14f;
// double area=pi*r*r;
// System.out.println("the area of circle is "+area);
// }
// }
// public class first{
//   public static void main(String args[]){
//     int n=2345;
//     int a= n%10;
//     n=n/10;
//     int b=n%10;
//     n=n/10;
//     int c=n%10;
//     n=n/10;
//     int d=n%10;
//     int sum=a+b+c+d;
//     System.out.println("the sum of digits is "+sum);
//   }
// }

// public class first{
//   public static void main(String args[]){
//     int n=2398;
//     int rev=0;
//     int a=n%10;
//     rev=rev*10+a;
//     n=n/10;
//     int b=n%10;
//     rev=rev*10+b;
//     n=n/10;
//     int c=n%10;
//     rev=rev*10+c;
//     n=n/10;
//     int d=n%10;
//     rev=rev*10+d;
//     System.out.println("the reverse of the number is "+rev);
//   }
// }
// public class first{
//   public static void main(String args[]){
//     int a=5;
//     int b=10;
//     int temp;
//     System.out.println("Before swapping: a="+a+" b="+b);
//     temp=a;
//     a=b;
//     b=temp;
//     System.out.println("After swapping: a="+a+" b="+b);
//   }
// }

// import java.util.*;
// public class first{
//   public static void main(String args[]){
//     Scanner sc=new Scanner(System.in);
//     System.out.print("Enter radius of circle: ");
//     int r=sc.nextInt();
//     System.out.print("area of circle is: "+3.14*r*r);
//     sc.close();
  
//   }
// }

// import java.util.*;
// public class first{
//   public static void main(String args[]){
//     Scanner sc=new Scanner(System.in);
//     System.out.print("Enter temperature in Celsius: ");
//     float c=sc.nextFloat();
//     float f=(c*9/5)+32;
//     System.out.print("Temperature in Fahrenheit: "+f);
//     sc.close();
  
//   }
// }
import java.util.*;
public class first{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter number: ");
    double n=sc.nextDouble();
    double squareRoot=Math.sqrt(n);
    System.out.print("Square root of "+n+" is: "+squareRoot);
       sc.close();
  }
}