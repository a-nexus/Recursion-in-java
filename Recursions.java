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

import java.util.*;
public class Recursions{
    public static void printNum(int start,int end){
        System.out.print(start+"\t");
        if(start==end){
            return;
        }else{
            printNum((start+1),end);
        }

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER THE NUMBER WHERE YOU HAVE TO START THR PRINTING:");
        int start=sc.nextInt();
        System.out.print("ENTER THE NUMBER WHERE YOU HAVE TO END THE PRINTING:");
        int end=sc.nextInt();
        printNum(start,end);
    }
}