// Hollow Rectangle Pattern
// * * * * *
// *       *
// *       *
// * * * * *
// public class pattern {
//   public static void main(String args[]){
//     int n=4;
//     int m=5;
//     for(int i=1;i<=n;i++){
//       for(int j=1;j<=m;j++){
//         if(i==1 || j==1 || i==n || j==m){
//           System.out.print("* ");
//         }
//         else{
//         System.out.print("  ");
//       }}
//       System.out.println();
//     }
//   }
// }

// inverted half pyramid
// * * *  
// * *  
// *  
//  public class pattern {
//   public static void main(String args[]){
//     int n=5;
//     for(int i=1;i<=n;i++){
//       for(int j=i;j<=n;j++){
//         System.out.print("* ");
//       }
//       System.out.println();
//     }
//   }
// }

//inverted half pyramid(180 deg rotated)
//    *
//   **
//  ***
  // public class pattern {
  //   public static void main(String args[]){
  //     int n=5;
  //     for(int i=1;i<=n;i++){
  //       for(int j=1;j<=n;j++){
  //         if(j<=n-i){
  //           System.out.print(" ");
  //         }
  //         else{
  //           System.out.print("*");
  //         }
  //       }
  //       System.out.println();
  //     }
  //   }
  // }

  // 1
  // 1 2
  // 1 2 3

// public class pattern {
//   public static void main(String args[]){
//     int n=5;
//     for(int i=1;i<=n;i++){
//       for(int j=1;j<=i;j++){
//         System.out.print(j+" ");
//       }
//       System.out.println();
//     }
//   }
// }
//    *****
//   *****
 // *****
 //*****
 //****
public class pattern{
  public static void main(String args[]){
    int n=5;
    for(int i=1;i<=n;i++){
      for(int j=1;j<=n-i;j++){
        System.out.print(" ");
      }
      for(int j=1;j<=n;j++){
        System.out.print("* ");
      }
      System.out.println();
    }
  }
}