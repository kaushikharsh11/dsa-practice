// public class uni {
//     public static void main(String[] args){
        
//         int[] a = {1,4,5,3,6,77,8};

//         int max = a[0];
//         for(int i = 0; i <= a.length - 1;i++){
//             if(a[i] >= max){
//                 max = a[i];
//             }

//         }
//         System.out.println(max);
//     } 
// }

// import java.util.*;
// class uni {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         System.out.println("enter the number of element: ");
//         int n = sc.nextInt();

//         int[] arr = new int[n];

//         System.out.println("enter " + n + " integer");
//         for(int i = 0; i < n; i++){
//             arr[i] = sc.nextInt();
//         }

//         System.out.println("you entered: ");
//         for(int i = 0; i < n; i++){
//             System.out.print(arr[i] + " ");
//         }
//         System.out.println();
//         int countodd = 0;
//         int counteven = 0;
//         for(int i = 0; i < n; i++){
//             if(arr[i] % 2 == 0){
//                 counteven = counteven + 1;
//             }
//             else if(arr[i] % 2 != 0){
//                 countodd = countodd + 1;
//             }
//         }
//         System.out.println("number of total even in array = " + counteven);
//         System.out.println("number of total odd in array = " + countodd);
//         sc.close();
//     }
// }

// class uni{
//     public static void main(String[] args){
//         //we take 1st number of int form
//         int num1 = 2;
//         //we take 2nd number of int form
//         int num2 = 2;
//         //now we take an variable sum which add num1 and num2
//         int sum = num1 + num2;
//         //now we print the sum
//         System.out.println(sum);
//     }
// }


// class uni {
//     public static void main(String[] args){
//         int _p = 2;
//         float $r = 5.3f;
//         System.out.println(_p);
//         System.out.println($r);
//     }
// }

// class uni {
//     static int a = 5;
//     public static void main(String[] args){
//         //int a = 5;
//         int b = 10;
//         System.out.println(uni.a);
//         System.out.println(b);

//     }
// }

// class uni {
//     public static void main(String[] args){
//         int a = 5;
//         float b = 5.4f;
//         String c = "akarsh";
//         char d = 'n';
//         System.out.println(a);
//         System.out.println(b);
//         System.out.println(c);
//         System.out.println(d);
//     }
// }

// import java.util.*;
// class uni {
//     public static void main(String[]args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter first number:");
//         int a = sc.nextInt();
//         System.out.print("enter second number:");
//         int b = sc.nextInt();
//         System.out.println("sum of first and second is = "+ (a+b));

//         sc.close();
//     }
// }

// import java.util.*;
// class uni {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("ENTER size of array: ");
//         int n = sc.nextInt();

//         int[] arr = new int[n];
//         System.out.print("enter " + n + " intezer :");
//         for(int i = 0; i < n; i++){
//             arr[i] = sc.nextInt();
//         }
//         System.out.print("you enter Array : ");
//         for(int i = 0;i < n; i++){
//             System.out.print(arr[i] + " ");
//         }
//         System.out.println();
//         sc.close();
//     }
// }

// import java.util.*;
// class uni{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter an number : ");
//         int num = sc.nextInt();
//         int rev = 0;
//         while(num > 0){
//             rev = (rev*10) + (num % 10);
//             num = num / 10;
//         }
//         System.out.println(rev);
//         sc.close();
//     }
// }
                                            //PALINDROME//
// import java.util.*;
// class uni{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter any number to chrck if the number is palindrome or not: ");
//         int num = sc.nextInt();
//         int numa = num;
//         int rev = 0;
//         while(numa > 0){
//             rev = (rev * 10) + (numa % 10);
//             numa = numa / 10;
//         }
//         System.out.println("reverse of num is = " + rev);
//         if(num == rev){
//             System.out.println("palindrome");
//         }
//         else{
//             System.out.println("not palindrome");
//         }
//         sc.close();
//     }
// }
// import java.util.Scanner;
// class uni {
//     public static void main(String[] args){
//         Scanner sc= new Scanner (System.in);
//         int n= sc.nextInt();
//         String text ="*";
//         String space = " ";
//         for (int i=1;i<n+1;i++ ){
//             if ( i<(n+1)/2){
//                 int y=(2*n)-(n/2)-1;
//                 System.out.println(text.repeat(1) + space.repeat(y)+ text.repeat(i));
//             }
//             if (i==(n+1)/2){
//                 int x = (2*n)+1;
//                 System.out.println(text.repeat(x));
//             }
//             if(i>(n+1)/2){
//                 int sn=n-i+1;
//                 int z=(n*2)-(n/2)-1;
//                 System.out.println(text.repeat(1) + space.repeat(z)+ text.repeat(sn));
//             }
//         }
//     } 
// }


// class uni{
//     public static void main(String[] args){
//         for(int i = 1 ; i <= 100;i++){
//             if(i >= 45 && i <= 65){
//                 continue;
//             }
//             System.out.print(i + " ");
//         }
//     }
// }

// class uni {
//     public static void main(String[] args){
//         int num = 100;
//         long bignum = num;
//         float floatnum = bignum;

//         System.out.println("int: "+ num);
//         System.out.println("long: "+ bignum);
//         System.out.println("float: "+ floatnum);
//     }
// }

// class uni{
//     public static void main(String[] args){
//         double d = 590.99;
//         int a = (int) d;
//         System.out.println(a);
//     }
// }

// class uni{
//     public static void main(String[] args){
//         int[] m = {1,5,9,0,2,5};

//         for(int i = 0; i<m.length;i++){
//             System.out.println("element at index" + i + ": "+ m[i]);
//         }
        
//     }
// }

// class uni{
//     public static void main(String[] args){
//         int[] arr = {10,20,30,40};
//         int key = 30;
//         boolean found = false;
//         for(int num : arr){
//             if(num == key){
//                 found = true;
//                 break;
//             }
//         }
//         System.out.println("found? " + found);
//     }
// }


// class uni{
//     public static void main(String[] args){
//         int[] arr = {1,2,3,4,5};
//         for(int i = arr.length;i > 0 ; i--){
//             System.out.print(i+" ");
//         }
//     }
// }

class uni{
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        int sum = 0;
        for(int i = 0; i <= arr.length - 1; i++){
            sum += arr[i];
        }
        System.out.println("sum of all the element of arrays is = "+ sum);
    }
}

// class uni{
//     public static void main(String[] args){
//         int[] arr = {1,2,3,4,5};
//         boolean shorted = true;
//         for(int i = 0 ; i < arr.length - 1;i++){
//             if(arr[i] > arr[i+1]){
//                 shorted = false;
//                 break;
//             }
//         }
//         System.out.println("shorted array is = "+ shorted);
//     }
// }