import java.util.*;
public class large1 {
    static String multiply(String x, String y)
    {
        x = x.replaceFirst("^0+(?!$)", "");
        y = y.replaceFirst("^0+(?!$)", "");

        int n = Math.max(x.length(), y.length());
        if(n == 1)

        return Integer.toString((x.charAt(0) - '0') * (y.charAt(0) - '0'));  
        x = String.format("%"+n+"s",x).replace(' ' , '0');
        y = String.format("%"+n+"s",y).replace(' ' , '0');

        int half = n/2;

        String a = x.substring(0,half);
        String b = x.substring(half);
        String c = y.substring(0, half);
        String d = y.substring(half);


        String ac = multiply(a,c);
        String bd = multiply(b,d);
        String adbc = add(multiply(a,d), multiply(b,c));

        String part1 = ac + "0".repeat(2 * (x.length() - half));
        String part2 = adbc + "0".repeat(x.length() - half);
        return add(add(part1,part2), bd);
    }

    //Funciton to add two large number
    static String add(String a , String b)
    {
        StringBuilder result = new StringBuilder();
         int carry = 0;

        int i = a.length() - 1 , j = b.lenght()-1 ;
        while (i>=0 || j>=0 || carry > 0)
        {
            int sum = carry;
            if(i>=0) sum += a.charAt(i--) - '0';
            if(j>=0) sum +=b.charAt(j--) - '0';

            result.append(sum%10);
            carry = sum/10;
        }

        return result.reverse().toString().replaceFirst("^0+(?!$)","");
    }

    //Main Function 

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the large number");
        String num = sc.nextLine();

        String result = multiply(num , num);
        System.out.println("Square of the number is :-");
        System.out.println(result);
    }
}