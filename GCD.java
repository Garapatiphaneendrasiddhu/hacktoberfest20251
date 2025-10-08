import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int m = sc.nextInt();
        
        int gcd = 1;
        
        for(int i = Math.min(n,m); i>= 1; i--)
        {
            if(n%i == 0 && m%i == 0)
            {
                gcd = i;
                break;
            }

        }
        
        System.out.println(gcd);
    }
}
