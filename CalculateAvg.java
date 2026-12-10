//import scanner

import java.util.Scanner;
 
public class CalculateAvg{
     static public void main(String []ar){
           int marks , n = 5 ;
	   double  sum=0, avg;
           // create a scanner to read/scan input
           Scanner sc = new Scanner(System.in);
	   //accept marks 5 times 
	   System.out.println("Enter makrs of 5 students ");
           int cnt=0;
           while( cnt<n)
           {
	     // read marks for current student    
             marks = sc.nextInt();
             //add marks into sum  
             sum += marks ;
             // inrement counter
             cnt++;  
 	   }
           //calculate average 
           avg = sum / n ;
	   System.out.println("sum = "+ sum);
	   System.out.println("average = "+ avg);
     }
}