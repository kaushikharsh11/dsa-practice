/* 
public class pattern {
    public static void main(String[] args) {
        for(int i = 1 ; i <= 4; i++) {
            for(int j = 1; j <= 5; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
*/


// import java.util.*;
//  public class pattern {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("enter the length and breath for your solid rectangular: ");
//         int n = sc.nextInt();
//         int m = sc.nextInt();

//         for(int i = 1; i <= n; i++) {
//             for(int j = 1; j <= m; j++) {
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//         sc.close();
//     }
//  } 


// import java.util.*;
// public class pattern {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter the length and breath for your hollow rectangular: ");
//         System.out.print("n = ");
//         int n = sc.nextInt();
//         System.out.print( "m = ");
//         int m = sc.nextInt();

//         for(int i = 1; i <= n; i++) {
//             for(int j = 1; j <= m; j++){
//                 if(i == 1 || j == 1 || i == n || j == m){
//                     System.out.print("*");
//                 }
//                 else {
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }
//         sc.close();
//     }
// }


// import java.util.*;
// public class pattern {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the size of your  half pramid: ");
//         int n = sc.nextInt();

//         for(int i = 1; i <= n; i++){
//             for(int j = 1 ;j <= i ;j++ ){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//         sc.close();
//     }
// }


// import java.util.*;
// public class pattern {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("entr the size of your half reverse pramid:");
//         int n = sc.nextInt();

//         for(int i = n; i >= 1; i--) {
//             for(int j = 1; j <= i; j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//         sc.close();
//     }
// }


// import java.util.*;
// class pattern {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
        
//         for(int i = 1; i <= n; i++){
//             for(int j = 1; j <= n-i ; j++) {
//                 System.out.print(" ");
//             }
//             for(int j = 1; j <= i; j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//         sc.close();
//     }
// }

//--------------------------------------------------HALF PYRAMID WITH NUMBERS-----------------------------------------
// class pattern {
//     public static void main(String[] args) {
//         int n = 5;
//         for(int i = 1 ; i <= n; i++){
//             for(int j = 1; j <= i; j++){
//                 System.out.print(j + " ");
//             }
//             System.out.println();
//         }
//     }
// }

//-------------------------------------------------INVERTED HALF PYRAMID WITH NUMBERS------------------------------
// class pattern {
//     public static void main(String[] args) {
//         int n = 7;
//         for(int i = n; i >= 1; i--) {
//             for(int j = 1; j <= i; j++) {
//                 System.out.print(j + " ");
//             }
//             System.out.println();
//         }
//     }
// }


//-------------------------------------------------FLOYD'S TRIANGLE-----------------------------------
// class pattern {
//     public static void main(String[] args) {
//         int n = 5;
//         int number = 1;
        
//         for(int i = 1; i <= n; i++) {
//             for(int j = 1; j <= i; j++) {
//                 System.out.print(number + " ");
//                 number++;
//             }
//             System.out.println();
//         }
//     }
// }


//--------------------------------------------------  0-1 TRIANGLE-------------------------------------- 

// class pattern {
//     public static void main(String[] args) {
//         int n = 5;

//         for(int i = 1; i <= n; i++) {
//             for(int j = 1; j <= i; j++) {
//                 int sum = i+j;
//                 if(sum % 2 == 0) {
//                 System.out.print("1 ");
//                 }
//                 else {
//                     System.out.print("0 ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }


class pattern {
        public static void main (String[] args) {
        int n = 5;
        // upper half
        for( int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            int spaces = 2*(n-i);
            for(int j = 1 ; j <= spaces;j++){
                System.out.print(" ");
            }

            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println( );
        }
        //lower half

        for( int i = n; i >= 1; i--) {
            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            int spaces = 2*(n-i);
                    for(int j = 1 ; j <= spaces;j++){
                System.out.print(" ");
            }

            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println( );
        }
    }
}