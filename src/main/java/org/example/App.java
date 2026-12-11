package org.example;
import java.util.Scanner;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Scanner sc=new Scanner(System.in);
        int a,b;
        a= sc.nextInt();
        b=sc.nextInt();
        int s= a+b;

        System.out.println( "Sum= " +s);
    }
}
