// import java.util.*;


// public class Recursions {
//     public static void printNumber(int num){
//       System.out.println(num);
//       if(num==1){
//         return;
//       }else{
//       printNumber(num-1);
//     }
// }
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("ENTER THE NUMBER WHICH YOU WANT TO PRINT IN DECENDING ORDER:");
//         int num=sc.nextInt();
//         printNumber(num);

//     }
    
// }


//NEXT QUESTION PRINT THE NUMBER FROM WHERE THE USER WANT AND WHERE TO END BY USING RECURSION

// import java.util.*;
// public class Recursions{
//     public static void printNum(int start,int end){
//         System.out.print(start+"\t");
//         if(start==end){
//             return;
//         }else{
//             printNum((start+1),end);
//         }

//     }
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("ENTER THE NUMBER WHERE YOU HAVE TO START THR PRINTING:");
//         int start=sc.nextInt();
//         System.out.print("ENTER THE NUMBER WHERE YOU HAVE TO END THE PRINTING:");
//         int end=sc.nextInt();
//         printNum(start,end);
//     }
// }

//PRINT THE SUM OF N NATURAL NUMBER BY USING RECURSION

// import java.util.*;
// public class Recursions{
//     public static void printSum(int start,int end,int sum){
//               sum+=start;
        
//         if(start==end){
//           System.out.println(sum);
//             return;
//         }
       
       
//         printSum(start+1,end,sum);
            


//     }
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("ENTER THE NUMBER WHERE YOU WANT TO START SUM:");
//         int start=sc.nextInt();
//         System.out.print("ENTER THE NUMBER WHERE YOU WANT TO END THE:");
//         int end=sc.nextInt();
//         int sum=0;
//         printSum(start,end,sum);
//     }
// }


//PRINT FACTORIAL OF N NUMBERS BY RECURSION

// import java.util.*;
// public class Recursions{
//     public static void printFactorial(int num,int end,int multi){
//         multi=multi*num;
//         if(num==end){
//             System.out.println(multi);
//             return;
//         }else{
//             printFactorial(num-1,end,multi);
//         }
//     }
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("ENTER THE NUMBER:");
//         int fact=sc.nextInt();
//         printFactorial(fact-1, 1, fact);
//     }
// }

//PRINT THE FIBONACCI SEQUENCE TILL NTH TERM

import java.util.*;
public class Recursions{
    public static void printFibonacci(int num,int arr[],int start){
        arr[0]=0;
        arr[1]=1;
        if(start>=num){
            return;

        }
        arr[start]=arr[start-1]+arr[start-2];
        printFibonacci(num, arr, start+1);
        

        
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER THE NUMBER WHERE YOU WANT TO PRINT FIBONACCI SERIES:");
        int size=sc.nextInt();
        int[] arr=new int[size];
        int start=2;
        printFibonacci(size, arr,start);
        for(int i=0;i<size;i++){
           System.out.print(arr[i]+"\t");
        }
    }

}
