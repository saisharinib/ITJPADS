package CHAPTER_2.PE;

import java.util.Scanner;

public class Financial_application {
    static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("Enter the subtotal and gratuity rate:");
        double subtotal=input.nextInt();
        double gratuity=input.nextInt();
        double rate= gratuity/100;
        double gratuity_dollars=rate*subtotal;
        double total= rate*subtotal+subtotal;
        System.out.println("gratuity is $"+ gratuity_dollars+" and total is $"+total);
    }
}
