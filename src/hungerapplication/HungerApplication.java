/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hungerapplication;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class HungerApplication {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Hi, what is your name?");
        String name = sc.nextLine();
        
        System.out.print("Hi " + name + ",what is your favourite " + "meal?");
        String favMeal = sc.nextLine();
        
        //Priming input => gains us entry inside the loop
        System.out.println(name + "are you hungry? ");
        String hungry = sc.nextLine().toLowerCase();
        //String SanitizedHungry = equalsIgnoreCase(hungry);
        
        while(hungry.equals("yes")){
            System.out.println("You can take another bite of " + favMeal);
            
            System.out.println(name + "are you still hungry?");
            hungry = sc.nextLine().toLowerCase();
        }//end of first while
        
        while(!hungry.equalsIgnoreCase("yes")&&!hungry.equalsIgnoreCase("no")){
            System.out.println("Please select either YES or NO");
            System.out.println(name + "You can take another bite of " + favMeal);
        }
        
        System.out.println();
    }
    
}
