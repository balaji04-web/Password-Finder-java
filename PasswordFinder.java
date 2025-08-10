import java.io.*;
import java.util.*;
import java.lang.*;
public class PasswordFinder
{
    public static void main(String args[])
      {
          String a="bc";
          String upper="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
          String lower="abcdefghijklmnopqrstuvwxyz";
          String number="0123456789";
          String spl="@#₹_&-+()/*:;!?,.+-*/%=~|`•√π÷×§∆€¥$¢^°{}©®™✓[]<>";
          String comb=upper+lower+number+spl;
            //System.out.println(a.length());
          int count=0;
            while(true)
            {
          char pass[]=new char[a.length()];
          Random r=new Random();
                for(int i=0;i<a.length();i++)
          {
                pass[i]=comb.charAt(r.nextInt(comb.length()));
          }
                  String word=String.valueOf(pass);
            if(word.equals(a))
                {
                      System.out.println("\nYour Password is : "+word+" \n"+"Count of you tryed answer : "+count);
                      break;
                }
                else
                {
                      System.out.println("Can't able to find Password and you find Password is : "+word);
                      count++;
                }
          }
    }
}