
package q9;
class MathOperations{
    
    static int findGCD(int a, int b){
        int gcd=0;
        int min=Math.min(a, b);
        for(int i=min; i>=1; i--){
            if(a%i==0 && b%i==0){
                gcd=i;
                break;
            }
        }
        return gcd;
    }
    
    static int findLCM(int a, int b){
      int lcm=(a*b)/findGCD(a, b);
      return lcm;
    }
    
}
public class main {

    public static void main(String[] args) {
        System.out.println("GCD is: "+MathOperations.findGCD(4,8));
        System.out.println("LCM is: "+MathOperations.findLCM(4,3));
    }
    
}
