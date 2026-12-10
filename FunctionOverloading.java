public class FunctionOverloading {
    public static void main(String []ar){
        int a = 4 , b = 78;
        int max = (int)findMax(a,b); // type casting 
        System.out.println(" max ="+max);
        
        double d1 = 23.45, d2 = 21.67;
        double dmax = findMax(d1, d2);
        System.out.println(" dmax ="+dmax); 
    }
    // static int findMax(int m, int n){
    //     //return m > n  ? m : n;
    //     if( m > n)
    //         return m;

    //     return n;
    // }

    static double findMax(double m, double n){
        //return m > n  ? m : n;
        if( m > n)
            return m;

        return n;
    }

    static double findMax(double []data) 
    {
        double max = 0;
        for(int i= 0; i<data.length; i++){
            if(data[i] > max)
                max = data[i];
        }
        return max;
    }
}
