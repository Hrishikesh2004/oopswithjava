// import java.util.*;
// public class Arrays {
//     public static void main(String args[]){
//       Scanner sc=new Scanner(System.in);
//       System.out.print("enter the no of rows:");
//       int n=sc.nextInt();
//       System.out.print("enter the no of columns:");
//       int m=sc.nextInt();
//       int arr[][]=new int[n][m];
//       System.out.print("enter the elements of the array:");
//       for(int i=0;i<n;i++){
//          for(int j=0;j<m;j++){
//           arr[i][j]=sc.nextInt();
//          }
//       }
//       System.out.println("the elements of the array are:");
//       for(int i=0;i<n;i++){
//          for(int j=0;j<m;j++){
//           System.out.print(arr[i][j]+" ");
//          }
//          System.out.println();
//       }
//       sc.close();
//     }
// }

import java.util.*;
public class Arrays {
    public static void main(String args[]){
      Scanner sc=new Scanner(System.in);
      System.out.print("enter the no of rows:");
      int n=sc.nextInt();
      System.out.print("enter the no of columns:");
      int m=sc.nextInt();
      int arr[][]=new int[n][m];
      System.out.print("enter the elements of the array:");
      for(int i=0;i<n;i++){
         for(int j=0;j<m;j++){
          arr[i][j]=sc.nextInt();
         }
      }
      System.out.print("Enter element to search: ");
      int x=sc.nextInt();
      for(int i=0;i<n;i++){
         for(int j=0;j<m;j++){ 
           if(arr[i][j]==x){
             System.out.println("Element found at index: ("+i+","+j+")");}
            }
     }
      sc.close();
    }
}
