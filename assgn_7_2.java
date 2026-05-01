import java.util.*;
public class assgn_7_2
{
    public static void main()
    {
        int a,b,c,d,e,f,g,h,i;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1 for fibonacci series and Enter 2 for Sum");
        a = sc.nextInt();
        switch(a)
        {
            case 1 :
                System.out.println("Fibonacci Series");
                b=0;c=1;
                System.out.print(b+", "+c+", ");
                d=0;e=1;
                for(i=1;i<=8;i++)
                {
                f=d+e;
                System.out.print(f+", ");
                d=e;
                e=f;
        }
        break;
        case 2 :
            System.out.println("Enter two values for sum");
            g= sc.nextInt();
            h=sc.nextInt();
            i = g+h;
            System.out.println("Sum ="+i);
        }
    }
}    