/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hungerapp;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class HungerApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hi,what is your name?");
        String name = sc.nextLine();
        
        System.out.println("Hi"+ name +"what is your favourite"+"meal?");
        String favMeal= sc.nextLine();
        // TODO code application logic here
        
        System.out.println(name+"are you hungry");
        String hungry = sc.nextLine().toLowerCase();
        
        while(hungry.equals("yes")){
            System.out.println("you can take another bite of burger"+favMeal);
            System.out.println(name+"are you still hungry?");
            hungry = sc.nextLine().toLowerCase();
            
            
        }
        System.out.println("you are now full");
        
        
    }
    
}
