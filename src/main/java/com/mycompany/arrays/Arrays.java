package com.mycompany.arrays;
import java.util.Scanner;
        
public class Arrays 
{
    public static void main(String[] args) 
    {
        Scanner tt = new Scanner(System.in);
        String[] name = new String[5];
        
        for(int a = 0; a < 5; a++)
        {
            System.out.println("Enter student " + (a+1) + "'s name : ");
            name[a] = tt.next();        
        }
        
        System.out.println("\n\n\nNames....");
        
        for(int a = 0; a < 5; a++)
        {
            System.out.println(name[a]);
        }
    }
}
