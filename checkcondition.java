import java.util.Scanner;

public class checkcondition
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        String strvalue = sc.next();

        char[] arr = {'!','@','#','$','%','^','&','*'};

        String word = "";

        for(int i = 0; i < strvalue.length(); i++)
        {
            char ch = strvalue.charAt(i);

            if(ch >= 'A' && ch <= 'Z')
            {
                word += (char)(ch + 2);
            }
            else if(ch >= 'a' && ch <= 'z')
            {
                word += (char)(ch + 2);
            }
            else if (ch == '.')
            {
                word += " ";
            }    
        }
        System.out.print(word);
    }
}

