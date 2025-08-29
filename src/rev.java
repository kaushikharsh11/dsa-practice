// import java.util.*;

// public class rev {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the first number:");
//         int a = sc.nextInt();
//         System.out.print("Enter the second number:");
//         int b = sc.nextInt();

//         System.out.println("Choose the operation given below ->");
//         System.out.println("1 : + (Addition)");
//         System.out.println("2 : - (Subtraction)");
//         System.out.println("3 : * (Multiplication)");
//         System.out.println("4 : / (Division)");
//         System.out.println("5 : % (Reminder)");

//         int command = sc.nextInt();
//         int result;

//         switch(command) {
//             case 1 : result = a + b;
//             System.out.println("result = " + result);
//             break;
//             case 2 : result = a - b;
//             System.out.println("result = " + result);
//             break;
//             case 3 : result = a * b;
//             System.out.println("result = " + result);
//             break;
//             case 4 : result = a / b;
//             System.out.println("result = " + result);
//             break;
//             case 5 : result = a % b;
//             System.out.println("result = " + result);
//             break;  
//         }
//         sc.close();

//     }
// }


// import java.util.*;
// class rev {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Entr any year you want to check it is a leap yea or not : ");
//         int year = sc.nextInt();
//         //int  year = 2024;

//         if(year % 400 == 0) {
//             System.out.println("it is leap year");
//         }
//         else if(year % 100 == 0) {
//             System.out.println("it is not a leap year");
//         }
//         else if(year % 4 == 0) {
//             System.out.println("it is a laep year");
//         }
//         else {
//             System.out.println("not a leap year");
//         }
//         sc.close();
//     }
//}


// import java.util.*;
// class rev {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the side of your triangle to check the type of it : ");
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();

//         if(a == b && b == c){
//             System.out.println("Equilateral triangle");
//         }
//         else if(a == b || b == c || c == a) {
//             System.out.println("isosceles triangle");
//         }
//         else {
//             System.out.println("scelene triangle");
//         }
//         sc.close();
//     }
//}


// import java.util.*;
// class rev {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter you electricity unit : ");
//         int unit = sc.nextInt();

//         if(unit <= 100) {
//             double bill = (unit * 1.5);
//             System.out.println("bill = " + bill);
//         }
//         else if(unit <= 200) {
//             double bill = (unit * 2.5);
//             System.out.println("bill = " + bill);
//         }
//         else {
//             double bill = (unit * 3.5);
//             System.out.println("bill = " + bill);
//         }
//         sc.close();
//     }
// }


// import java.util.*;
// class rev {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter any number you want table of: ");
//         int n = sc.nextInt();
        
//         for(int i = 1; i <= 10; i++) {
//            System.out.println(n * i);
//         }
//         sc.close();
//     }
// }


// import java.util.*;
// class rev {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter the number till you want first n odd number: ");
//         int n = sc.nextInt();

//         for(int i = 0; i <= n; i++) {
//             System.out.println(2*i + 1);
//         }
//         sc.close();
//     }
// }

// import java.util.*;
// class rev {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);    
//         System.out.print("Enter the number you want first n natural number in reverse form: ");
//         int n = sc.nextInt();

//         for(int i = n; i >= 0; i--) {
//             System.out.println(i);
//         }
//         sc.close();
//     }
// }

//-------------------------------------------------------PATTERN PRINTING-----------------------------------

// 1. *
//    **
//    ***
//    ****


// class rev {
//     public static void main(String[] args) {
//         int n = 4;

//         for(int r = 1; r <= n; r++){
//             for(int c = 1; c <= r; c++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }


// 2. ****
//    ***
//    **
//    *


// class rev {
//     public static void main(String[] args) {
//         int n = 4;

//         for(int r = 1; r <= n; r++){
//             for(int c = 1; c <= n-r + 1; c++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }


// 3. 1
//    1 2
//    1 2 3
//    1 2 3 4 
//    1 2 3 4 5 


// class rev {
//     public static void main(String[] args) {
//         int n = 5;
        
//         for(int r = 1; r <= n; r++){
//             for(int c = 1; c <= r; c++){
//                 System.out.print(c + " ");
//             }
//             System.out.println();
//         }
//     }
// }


//------------------------------------------------function--------------------------------------
// import java.util.*;
// class rev {
//     public static void PrintMyName(String name){
//         System.out.println(name);
//         return;
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         String name = sc.next();

//         PrintMyName(name);
//         sc.close();
//     }
// }

// import java.util.*;
// class rev {
//     public static int CalculateSum(int a , int b) {
//         int sum = a + b;
//         return sum;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();

//         int sum = CalculateSum(a , b);
//         System.out.println("the sum of given two number is = " + sum);
//     }
// }

// import java.util.*;
// class rev {
//     public static int CalculateProduct(int a , int b) {
//         int product = a * b;
//         return product;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();

//         int product = CalculateProduct(a, b);
//         System.out.println("the product of given two numer is = " + product);
//     }
// }


// import java.util.*;
// class rev {
//     public static void FindFactorial(int a) {
//         int fact = 1;
//         if( a < 0){
//             System.out.println("invalid number");
//             return;
//         }
//         for(int i = a; i >= 1; i--){
//             fact = fact * i;
//         }
//         System.out.println(fact);
//         return;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();

//         FindFactorial(a);
        
//         sc.close();
//     }
// }


// import java.util.*;
// class rev {
//     public static void TableMaker(int n) {
//         for(int i = 1; i <= 10; i++){
//             int table = n * i;
//             System.out.println(n + "x" + i + "=" + table);
//         }
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the number you want to print table : ");
//         int n = sc.nextInt();
//         TableMaker(n);

//         sc.close();
//     }
// }


// import java.util.*;
// class rev{
//     public static void PrimeChecker(int n) {
//         int count = 0;
//         for(int i = 1; i <= n; i++){
//             if(n % i == 0){
//                 count++;
//             }
//         }
//         if(count == 2) {
//             System.out.println("Prime number");
//         }
//         else {
//             System.out.println("not a prime number");
//         }
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the numbert to check the number is prime or not : ");
//         int n = sc.nextInt();
//         PrimeChecker(n);
        
//         sc.close();
//     }
// }


// import java.util.*;
// class rev {
//     public static void OddEvenChecker(int n){
//         if(n % 2 == 0){
//             System.out.println("Even");
//         }
//         else {
//             System.out.println("Odd");
//         }
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the number you want to check odd or even : ");
//         int n = sc.nextInt();
//         OddEvenChecker(n);

//         sc.close();
//     }
// }


// import java.util.*;
// class rev {
//     public static void AverageChecker(int a,int b,int c){
//         int average = (a+b+c) / 3;
//         System.out.println("average is = " + average);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter 3 number to find the average ; ");
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();

//         AverageChecker(a, b, c);
//         sc.close();
//     } 
// }


// import java.util.*;
// class rev {
//     public static void OddSum(int n) {
//         int sum = 0;
//         for(int i = 1 ; i <= n ; i++) {
//             if(i % 2 != 0){
//                 sum = sum + i;
//             }
//         }
//         System.out.println("sum of all odd number from 1 to n is = " + sum);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("write value of n : ");
//         int n = sc.nextInt();
//         OddSum(n);

//         sc.close();
//     }
// }

// import java.util.*;
// class rev {
//     public static void GreatestChecker(int a , int b) {
//         if(a > b){
//             System.out.println("a is greater");
//         }
//         else if(a < b){
//             System.out.println("b is greater");
//         }
//         else if(a == b){
//             System.out.println("a and b is equal");
//         }
//         else {
//             System.out.println("invalid number");
//         }
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter a: ");
//         int a = sc.nextInt();
//         System.out.print("enter b: ");
//         int b = sc.nextInt();
//         GreatestChecker(a, b);

//         sc.close();
//     }
// }

//-----------------------------------------------------FIBONACCI SERIES---------------------------------------------------------------------------
// import java.util.*;
// class rev {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the nth term: ");
//         int n = sc.nextInt();
//         int a = 0 , b = 1,c;
//         System.out.println("Fibonacci Series till given term is: ");

//         for(int i = 1;i <= n; i++){
//             System.out.print(a + " ");
//             c = a + b;
//             a = b;
//             b = c;
//         }
//         sc.close();
//     }
// }
//-----------------------------------------------------------------------------------------------------------------------------------------------
// import java.util.*;
// class rev {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter ant character: ");
//         char ch = sc.next().charAt(0);

//         if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')){
//             System.out.println("this is an alphabates");
//         }
//         else if (ch >= 0 && ch <= 9){
//             System.out.println("this is an digit");
//         }
//         else {
//             System.out.println("this was an special symbol");
//         }
//         sc.close();
//     }
// }


//  --------------------------------  electricty bill calculater
//                                 up to 100 units      → ₹5 per unit
//                                 101–300 units        → ₹7 per unit
//                                 above 300 units      → ₹10 per unit
// import java.util.*;
// class rev {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter total unit consumed = ");
//         int units = sc.nextInt();
//         int bill;

//         if(units <= 100){
//             bill = units * 5;
//         }
//         else if(units >= 300){
//             bill = (100 * 5) + (units - 100) * 7;
//         }
//         else{
//             bill = (100 * 5) + (200 * 7) + (units - 300) * 10;
//         }
//         System.out.println("your electricity bill is = Rs "+ bill);
//         sc.close();
//     }
// }

// import java.util.*;
// class rev {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("menu ->");
//         System.out.println("1. addition");
//         System.out.println("2. subtraction");
//         System.out.println("3. multiplication");
//         System.out.println("4. division");
//         System.out.println("enter any choice (1-4)");
//         int choice = sc.nextInt();

//         System.out.print("enter first number: ");
//         int a = sc.nextInt();
//         System.out.print("enter second number: ");
//         int b = sc.nextInt();
//         int result;
//         if(choice == 1){
//             result = a + b;
//             System.out.println("result is = "+ result);
//         }
//         else if(choice == 2){
//             result = a - b;
//             System.out.println("result is = "+ result);
//         }
//         else if(choice == 3){
//             result = a * b;
//             System.out.println("result is = "+ result);
//         }
//         else if(choice == 4){
//             result = a / b;
//             System.out.println("result is = "+ result);
//         }
//         else{
//             System.out.println("invalid choice choose in the given range(1-4)");
//         }
//     sc.close();
//     }
// }

// import java.util.*; 
// class rev {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter side of triangle to check it is valid or not:");
//         System.out.print("enter first side: ");
//         int s1 = sc.nextInt();
//         System.out.println("enter second side: ");
//         int s2 = sc.nextInt();
//         System.out.println("enter third side: ");
//         int s3 = sc.nextInt();

//         if(s1 + s2 > s3 && s1 + s3 > s2 && s2 + s3 > s1){
//             System.out.println("valid triangle");
//         }
//         else{
//             System.out.println("not valid");
//         }
//     }
// }

// import java.util.*;
// class rev {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("type an single character to check its type: ");
//         char c = sc.next().charAt(0);
//         if((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')){
//             System.out.println(c +" is a alphabates");
//         }
//         else if(c >= '0' && c <= '9'){
//             System.out.println(c +" is a digits");
//         }
//         else{
//             System.out.println(c +" is a special character");
//         }
//         sc.close();
//     }
// }
//-------------------------------------------------------ATM SIMMULATION
// import java.util.*;
// class rev {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter your current bank accout balance: ");
//         int b = sc.nextInt();
//         System.out.print("enter the amout you withdraw: ");
//         int w = sc.nextInt();

//         if(b >= w){
//             System.out.println("-> great you have sufficient balance");
//             int c = (b - w);
//             System.out.println(" And your current balance is = "+c);
//         }
//         else{
//             System.out.println("sorry.. insufficient balance");
//         }
//         sc.close();
//     }
// }

// ----------------------------------------------------LOGIN SIMULATION
// import java.util.*;
// class rev{
//     public static void main(String[] args){
//         String username = "harshkaushik11";
//         String password = "harsh123";
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter your username: ");
//         String username1 = sc.nextLine();
//         System.out.print("enter your password: ");
//         String password1 = sc.nextLine();

//         if((username.equals(username1)) && (password.equals(password1))){
//             System.out.println("conguration you have succesfully login");
//         }
//         else{
//             System.out.println("innvalid username and password TRY AGAIN");
//         }
//     }
// }


// import java.util.*;
// class rev{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter your annual income: ");
//         int in = sc.nextInt();
        
//         if(in <= 250000){
//             System.out.println("no tax");
//         }
//         else if(in > 250000 && in <= 500000){
//             System.out.println("you have to pay " + (in * 0.05) + " tax anually");
//         }
//         else if(in > 500000 && in <= 1000000){
//             System.out.println("you have to pay " + (in * 0.20) + " tax anually");
//         }
//         else{
//             System.out.println("you have to pay " + (in * 0.30) + " tax anually");
//         }
//     }
// }


//---------------------------------------------------------------LOOPS-------------------------------------------------------------
                                      //<------TableMaker------>
// import java.util.*;
// class rev {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter the number you want table of: ");
//         int n = sc.nextInt();
//         int table;
//         for(int i = 1; i <= 10; i++){
//             table = n * i;
//             System.out.println(n + "X" + i + "=" + table);
//         }
//     }
// }                
                                                    //<------------REVERSE OF DIGITS------------->

// import java.util.*;
// class rev {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter digits you want to reverse: ");
//         int num = sc.nextInt();
//         int reverse = 0;

//         while(num != 0){
//             int digit = num % 10;
//             reverse = reverse * 10 + digit;
//             num = num / 10; 
//         }
//         System.out.println("reverse of digit is = " + reverse);
//     }
// }
                                    //    --------PALINDROME---------
import java.util.*;
class rev{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter an publer to check if the number is palindrome or not: ");
        int num = sc.nextInt();
        int orginal = num;
        int reverse = 0;
        while(num != 0){
            int digit = num %10;
            reverse = reverse * 10 + digit;
            num = num/10;
        }
        System.out.println("reverse = "+ reverse);
        
        if(reverse == orginal){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
}


// import java.util.*;
// class rev {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter an number for finding the sum of factorial: ");
//         int f = sc.nextInt();
//         int fact = 0;
//         for (int i = f; i > 0; i--){
//             fact = f*i; 
//         }
//         System.out.println(fact);

//     }
}