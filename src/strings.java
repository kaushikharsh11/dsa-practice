
// public class strings {
//     public static void main(String[] args){
//         //concatination
//         String firstname = "harsh";
//         String lastname = "kaushik";
//         String fullname = firstname + " " + lastname;
//         System.out.println("your full name is: "+fullname);

//         //charAt
//         for(int i = 0; i < fullname.length(); i++){
//             System.out.println(fullname.charAt(i));
//         }

        //compareTo


        // String name1 = "harsh";
        // String name2 = "harshkaushik";
        // if(name1.compareTo(name2) == 0){
        //     System.out.println("name1 and name2 are equal");
        // }
        // else{
        //     System.out.println("name1 and name2 are not equal");
        // }

        //substring

//         String sentence = "sallu bhai k aage koi boal sakta hai kya";
//         String name = sentence.substring(0,6);
//         System.out.println(name);
//     }
// }


//homework question 1

// import java.util.*;
// class strings{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("enter number of string you want to calculate : ");
//         int size = sc.nextInt();
//         String array[] = new String[size];
//         int totallength = 0;
        
//         for(int i = 0;i<size;i++){
//             array[i] = sc.next();

//             totallength += array[i].length();
//         }
//         System.out.println("the combined length of all those string you entered is = "+ totallength);
//         sc.close();
//     }
// }


//HOMEWORK QUESTION 2

// import java.util.*;
// class strings{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         String str = sc.next();
//         String result = "";

//         for(int i = 0 ; i < str.length();i++){
//             if(str.charAt(i) == 'e'){
//                 result += 'i';
//             }
//             else {
//                 result += str.charAt(i);
//             }
//         }
//         System.out.println(result);
//         sc.close();
//     }
// }


// HOMEWORK QUESTION 3

// import java.util.*;
// class strings{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         String email = sc.next();
//         String username = "";

//         for(int i = 0;i<email.length();i++){
//             if(email.charAt(i) == '@'){
//                 break;
//             }
//             else {
//                 username += email.charAt(i);
//             }
//         }
//         System.out.println(username);
//         sc.close();
//     } 
// }

                                            //STRING BUILDER

// class strings {
//     public static void main(String[] args) {
//         StringBuilder sb = new StringBuilder("harsh kaushik");
//         System.out.println(sb);
//         //charAt index 0
//         System.out.println(sb.charAt(0));
//         //set chat at index 0
//         sb.setCharAt(0, 'p');
//         System.out.println(sb);
//         //.delete
//         sb.delete(0,1);
//         System.out.println(sb);
//         //.insert
//         sb.insert(4, 'h');
//         System.out.println(sb);
//         //.insert
//         sb.insert(0, 'h');
//         System.out.println(sb);
//         //.delete 
//         sb.delete(4,5);
//         System.out.println(sb);
//         //.append
//         sb.append(" ji");
//         System.out.println(sb);
//         //.length
//         System.out.println(sb.length());
//     }
// }


//              REVERSE OF STRING
// class strings{
//     public static void main(String[] args){
//         StringBuilder sb = new StringBuilder("harsh");
//         for(int i =0; i < sb.length()/2; i++){
//             int front = i;
//             int back = sb.length() -1 -i;
//             char frontChar = sb.charAt(front);
//             char backChar = sb.charAt(back);

//             sb.setCharAt(front, backChar);
//             sb.setCharAt(back,frontChar);
//         }
//         System.out.println(sb);
//     }
// }

// class string {
//     public static void main(String[] args){
//         StringBuilder s = new StringBuilder("HELLO");

//         for(int i = 0; i <= s.length()/2; i++){
//             int front = i;
//             int back = s.length() - 1 - i;

//             char frontChar = s.charAt(front);
//             char backChar = s.charAt(back);

//             s.setCharAt(front,backChar);
//             s.setCharAt(back,frontChar);
//         }
//         System.out.println(s);
//     }
// }

// import java.util.*;
// class string{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter an string you want to reverse : ");
//         String s = sc.next();
//         StringBuilder sb = new StringBuilder();
//         for(int i = s.length() - 1; i >= 0; i-- ){
//             sb = sb.append(s.charAt(i));
//         }
//         System.out.println(sb);
//     }
// }