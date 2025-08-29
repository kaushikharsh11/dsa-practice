// class Arrays {
//     public static void main(String[] args) {
//         int[] marks = new int[3];
        
//         marks[0] = 77;
//         marks[1] = 97;
//         marks[2] = 87;

//         //for(int i = 0; i < 3; i++)
//         for(int i = 2; i >= 0; i--){
//             System.out.println(marks[i]);
//         }
//     }
// }


// import java.util.*;
// class Arrays {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int size = sc.nextInt();
//         int[] number = new int[size];

//         for(int i = 0; i < size; i++){
//             number[i] = sc.nextInt();
//         }
//         int x = sc.nextInt();

//         for(int i = 0; i < number.length; i++){
//             if(number[i] == x){
//                 System.out.println("x for at index " + i);
//             }
//         }
//     }
// }

// import java.util.*;
// class Arrays {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter number of rows and column");
//         int row = sc.nextInt();
//         int column = sc.nextInt();

//         int[][] number = new int[row][column];
//         // this loop is for input
//         for(int i = 0; i < row; i++){
//             for(int j = 0; j < column; j++){
//                 number[i][j] = sc.nextInt();
//             }
//         }
//         // this loop is for output
//         for(int i = 0;i<row;i++){
//             for(int j = 0;j<column;j++){
//                 System.out.print(number[i][j] + " ");
//             }
//             System.out.println();
//         }
//         sc.close();
//     }
// }

// import java.util.*;
// class Arrays {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter number of rows and column: ");
//         int row = sc.nextInt();
//         int column = sc.nextInt();

//         int[][] matrix = new int[row][column];

//         for(int i = 0;i < row; i++){
//             for(int j = 0;j < column; j++){
//                 matrix[i][j] = sc.nextInt();
//             }
//         }
//         System.out.print("enter the number x that you want to search in this matrix: ");
//         int x = sc.nextInt();
//         for(int i = 0 ; i < row; i++){
//             for(int j = 0; j < column; j++){
//                 if(matrix[i][j] == x){
//                     System.out.println("x found at index: (" + i + "," + j + ")");
//                 }
//             }
//         }
//         sc.close();
//     }
// }

//----------------------create an arrays of 5 floats and calculate there sum----


// class Arrays {
//     public static void main(String[] args) {
//         float [] marks = {43.3f,32.2f,23.5f,34.3f,21.5f};
//         float sum = 0;
//         for(float element:marks){
//             sum = sum + element;
//         }
//         System.out.println("the sum is = " + sum);
//     }
// }



 