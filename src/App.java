// public class App {
//     public static void main(String[] args) throws Exception {
//         System.out.println("Hello, World!");
//     }
// }

// import java.util.*;

// public class App {
//     public static void main(String[] args) throws Exception {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int sum = a + b;
//         System.out.println(sum);
//         sc.close();
//     }
// }

// import java.util.*;
// class App {
//     public static void main(String[] args) throws Exception {
//         Scanner sc = new Scanner (System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int sum = a + b;
//         System.out.println(sum);
//         sc.close();
//     }
// }

                                                                     //IF-ELSE

// import java.util.*;
// class App{
//     public static void main(String[] args) throws Exception {
//         Scanner sc = new Scanner (System.in);
//         int age = sc.nextInt();

//         if(age >= 18) {
//             System.out.println("Adult");
//         }
//         else {
//             System.out.println("Not Adult");
//         }
//         sc.close();
//     }
// }


// import java.util.*;
// class App {
//     public static void main(String[] args) throws Exception {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();

//         if(n % 2 == 0) {
//             System.out.println("even");
//         }
//         else {
//             System.out.println("odd");
//         }
//         sc.close();
//     }
// }



// import java.util.*;
// class App {
//     public static void main(String[] args) throws Exception {
//         Scanner sc = new Scanner(System.in);

//         int a = sc.nextInt();
//         int b = sc.nextInt();

//         if(a == b) {
//             System.out.println("equal");
//         }
//         else{
//             if(a > b){
//             System.out.println("a is greater");
//             }
//             else {
//                 System.out.println("b is greater");
//             }
//         }
//         sc.close();
//     }
// }


// import java.util.*;
// class App {
//     public static void main(String[] args) throws Exception {
//         Scanner sc = new Scanner(System.in);
//         int button = sc.nextInt();

//         switch(button){
//             case 1 : System.out.println("hello");
//             break;
//             case 2 : System.out.println("namaste");
//             break;
//             case 3 : System.out.println("bye");
//             break;
//             default : System.out.println("invalid button");
//         }
//         sc.close();
//     }
// }


// import java.util.*;
// class App {
//     public static void main(String[] args) throws Exception {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("enter first number : ");
//         int a = sc.nextInt();
//         System.out.println("enter second number : ");
//         int b = sc.nextInt();

//         System.out.println("choose an operation");
//         System.out.println("1 : + ");
//         System.out.println("2 : - ");
//         System.out.println("3 : * ");
//         System.out.println("4 : / ");
//         System.out.println("5 : % ");

//         int command = sc.nextInt();
//         int result;
        
//         switch(command) {
//             case 1 :
//             result = a + b;
//             System.out.println("result: " + result);
//             break;
//             case 2 :
//             result = a - b;
//             System.out.println("result: " + result);
//             break;
//             case 3 :
//             result = a * b;
//             System.out.println("result: " + result);
//             break;
//             case 4 :
//             result = a / b;
//             System.out.println("result: " + result);
//             break;
//             case 5 :
//             result = a % b;
//             System.out.println("result: " + result);
//             break;
//             default : System.out.println("invalid command");

//             sc.close();
//         }
//     }
// }


//  java.util.*;import
// class App {
//     public static void main(String[] args) throws Exception {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter the first number : ");
//         int a = sc.nextInt();
//         System.out.print("enter the second number : ");
//         int b = sc.nextInt();

//         System.out.println("choose the operation : ");
//         System.out.println("1: + (additon)");
//         System.out.println("2: - (subtration)");
//         System.out.println("3: * (multiplication)");
//         System.out.println("4: / (division)");
//         System.out.println("5: % (reminder)");

//         int command = sc.nextInt();
//         int result;

//         switch(command) {
//             case 1:
//             result = a + b;
//             System.out.println("result: " + result);
//             break;
//             case 2:
//             result = a - b;
//             System.out.println("result: " + result);
//             break;
//             case 3:
//             result = a * b;
//             System.out.println("result: " + result);
//             break;
//             case 4:
//             result = a / b;
//             System.out.println("result: " + result);
//             break;
//             case 5:
//             result = a % b;
//             System.out.println("result: " + result);
//             break;
//             default: System.out.println("inalid command");
//         }
//         sc.close();
//     }
// }


// import java.util.*;
// class App {
//     public static void main(String[] args) throws Exception {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("enter the number of month you want to know : ");
//         int n = sc.nextInt();
//         switch(n) {
//             case 1: System.out.println("january");
//             break;
//             case 2: System.out.println("february");
//             break;
//             case 3: System.out.println("march");
//             break;
//             case 4: System.out.println("april");
//             break;
//             case 5: System.out.println("may");
//             break;
//             case 6: System.out.println("june");
//             break;
//             case 7: System.out.println("july");
//             break;
//             case 8: System.out.println("august");
//             break;
//             case 9: System.out.println("september");
//             break;
//             case 10: System.out.println("october");
//             break;
//             case 11: System.out.println("november");
//             break;
//             case 12: System.out.println("december");
//             break;
//         }
//         sc.close();
//     }
// }

                                                                //LOOPS

// class App {
//     public static void main (String[] args) throws Exception {
//         for(int a = 0; a < 11; a++) {
//             System.out.print(a + "");
//         }
//     }
// }


// class App {
//     public static void main(String[] args) throws Exception {
//         int i = 0;
//         do{
//             System.out.println(i);
//             i++;
//         }
//         while(i < 11);
//     }
// }


// import java.util.*;
// class App {
//     public static void main(String[] args) throws Exception {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter any number you want sum of  natural numbre: ");
//         int n = sc.nextInt();

//         int sum = 0;
//         for(int i = 0; i <= n; i++){
//             sum = sum + i;
//         }
//          System.out.println(sum);
//     sc.close();
//     }
// }

// import java.util.*;
// class App {
//     public static void main(String[] args) throws Exception {
//         Scanner sc = new Scanner(System.in);
        
//         System.out.print("enter the the number you want table of: ");
//         int n = sc.nextInt();
//         System.out.println("And your give number table is:  ");
//         for(int i = 1; i < 11; i++) {
//             System.out.println(n * i);
//         }
//     sc.close();
//     }
// }


// class App {
//     public static void main(String[] args) throws Exception {
//         for(; ;) {
//             System.out.println("harsh kaushik");
//         }
//     }
// }


// import java.util.*;
// class App {
//     public static void main(String[] args) throws Exception {
//         Scanner sc = new Scanner(System.in);
//         int choice;
//         int marks;
//         do{
//             System.out.println("enter 1 to input marks and 0 to stope: ");
//             choice = sc.nextInt();

//             if(choice == 1){
//                 System.out.println("enter students marks (out of 100): ");
//                 marks = sc.nextInt();
//             }

//         if(marks >= 90){
//             System.out.println("this is good");
//         }
//         else if(89 >= marks >= 60){
//             System.out.println("this is also good");
//         }
//         else if(59 >= marks >= 0){
//             System.out.println("this is also good as well");
//             System.out.println("because marks does't matter but our efforts does");
//         }
//         else {
//             System.out.println("invalid marks plz enter the marks bitween 0 to 100");
//         }
        
//     } while(choice != 0 );
//         System.out.println("programe ended");
    
//     sc.close();
//     }
// }


// import java.util.*;
// class App {
//     public static void main(String[] args) throws Exception{
//         Scanner sc = new Scanner(System.in);
//         int input;

//         do{
//             int marks = sc.nextInt();
//             if(marks >= 90){
//                 System.out.println("this is good");
//             }
//             else if(marks >= 60 && marks <= 89){
//                 System.out.println("this is also good");
//             }
//             else if(marks <= 50) {
//                 System.out.println("this is also good as well");
//             }
//             else {
//                 System.out.println("invalid");
//             }
//             System.out.println("want to continue ? (yes(1) or no(0))");
//             input = sc.nextInt();
//         }
//         while( input == 1);
//     sc.close();
//     }
// }


// import java.util.*;
// class App {
//     public static void main(String[] args) throws Exception {
//         Scanner sc = new Scanner(System.in);
//         int input;

//         do{
//             System.out.print("enter your marks : ");
//             int marks = sc.nextInt();
//             if(marks >= 90) {
//                 System.out.println("this is very good");
//             }
//             else if(marks <= 89 && marks >= 60){
//                 System.out.println("this is good");
//             }
//             else if(marks <= 50) {
//                 System.out.println("this is also well ");
//                 System.out.println("because efforts matter more then marks");
//             }
//             else {
//                 System.out.println("invalid");
//             }
//             System.out.println("want to continue? (yes(1) or no(0))");
//             input = sc.nextInt();
//         } while(input == 1);
//     sc.close();
//     }
// }


