import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
//        System.out.print("What is your name: ");
//        String name = input.nextLine();
//        System.out.print("Age: ");
//        int age = input.nextInt();
//        System.out.print("Year of study: ");
//        int year = input.nextInt();
//        input.nextLine();
//        System.out.print("Dream: ");
//        String dream = input.nextLine();
//
//        System.out.printf("%n%d --- %.5f --- %s%nName: %s%nAge:%d%nYear of study:%d%nDream: %s",42,9.5,"Good Morning",name,age,year,dream);
//        System.out.printf("%3$c %2$c %1$c%n", 'a','b','c');
//        System.out.printf("%,d",12434234);

//        System.out.printf("- - - - - - - - - - - - - - - - - -%n|%10s%4s%6s%4s%6s%4s%n","Category","|","Name","|","Bits","|");
//        System.out.println("- - - - - - - - - - - - - - - - - -");
//        System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");
//        System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");
//        System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");
//        System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");
//        System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");
//        System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");
//        System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");
//        System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");System.out.printf("|%10s%4s%6s%4s  %04d%4s%n","Floating","|","float","|",64,"|");
//
        // Problem 5
         System.out.print("Enter length of the sides and height of the Equilateral triangle: ");
         double side1 = input.nextDouble();
         double side2 = input.nextDouble();
         double area = Math.sqrt(3) / 4 * side1 * side1;
         double volume = area * side2;
         System.out.printf("The area is %.2f\nThe volume of the Triangular prism is %.2f", area,volume);
         //Problem 6
         System.out.print("\nCost: ");
         float cost = input.nextFloat();
         float tax = cost * 0.1f;
         float tip = cost * 0.18f;
         System.out.printf("\nTax is %.2f\nTip is %.2f\nTotal cost is %.2f", tax,tip,cost+tax+tip);
         //Problem 7
         System.out.print("Enter the driving distance: ");
         float distence = input.nextFloat();
         System.out.print("Enter miles per gallon: ");
         float miles = input.nextFloat();
         System.out.print("Enter price per gallon: ");
         float price = input.nextFloat();
         float cost_driving = distence / miles * price;
         System.out.printf("The cost of driving is $%.2f", cost_driving);

         //Problem 8
         System.out.print("\nEnter the number: ");
         int number = input.nextInt();
         System.out.println(number/1000 + number % 10 + (number - (number/1000) * 1000) / 100 + (number / 10)%10);

         //Problem 9
         System.out.print("\nEnter the numbers: ");
         int a = input.nextInt();
         int b = input.nextInt();
         int c = input.nextInt();
         int max = Math.max(a,Math.max(b,c));
         int min = Math.min(a,Math.min(b,c));
         int middle = a+b+c-max-min;
         System.out.printf("%d,%d,%d",min,middle,max);


    }
}