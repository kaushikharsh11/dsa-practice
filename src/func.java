// import java.util.*;
// class func {
//     public static void printMyName(String name) {
//         System.out.println(name);
//         return;
//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         String name = sc.next();
//         printMyName(name);

//         sc.close();
//     }
// }


// import java.util.*;

// class func {
//     public static int calculateSum(int a, int b){
//         int sum = a + b;
//         return sum;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int a = sc.nextInt();
//         int b = sc.nextInt();

//         int sum = calculateSum(a, b);
//         System.out.println(sum);
//         sc.close();
//     }
// }

// import java.util.*;
// class func {
//     public static int calculateProduct(int a,int b){
//         int product = (a * b);
//         return product;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();

//         int product = calculateProduct(a,b);
//         System.out.print("the product to number is: ");
//         System.out.println(product);
//         sc.close();

//     }
// }


import java.util.*;
class func {
    public static void calculateFact(int n){
        if(n < 0){
            System.out.println("invalid number");
            return;
        }
        int fact = 1;
        for(int i = n; i >= 1; i--){
            fact = fact * i;
        }
        System.out.println(fact);
        return;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //System.out.print("the fact of given number is: ");
        calculateFact(n);
        sc.close();
    }
}