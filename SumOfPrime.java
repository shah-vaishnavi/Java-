//import scanner

import java.util.Scanner;
 
public class SumOfPrime{
      static boolean isPrime(int num){    
          if(num<2)
             return false;
         for(int  d = 2; d <= num-1  ; d++)
         {
             // is d devides num 
             if(num % d == 0) 
               return false; 
         } 
         return true;
      }

    
     static public void main(String []ar){
           int n =5;
	   int  sum=0, cntPrime=0;
           // create a scanner to read/scan input
           Scanner sc = new Scanner(System.in);
	   //accept n numbers  
	   System.out.println("Enter "+n+" numbers ");
           int cnt=0;
           while( cnt<n)
           {
	     // read a number     
             int num = sc.nextInt();
             //if num is prime   
             if(isPrime(num)){
                 sum += num ;
                 cntPrime++; 
             }
         
             // inrement loop counter
             cnt++;  
 	   }
           // print count and sm of prime numbers 
           System.out.println("cntPrime  = "+ cntPrime);
	   System.out.println("sum = "+ sum);
	
     }
}