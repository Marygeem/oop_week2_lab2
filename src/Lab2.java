import java.util.Scanner;

public class Lab2 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);

        //Problme 1
//        System.out.print("Enter the number of cappucinos: ");
//        int cappucinos =scanner.nextInt();
//        System.out.print("Enter the number of muffins");
//        int muffins=scanner.nextInt();
//        double total_price=(cappucinos*4.50+muffins*3.00)*1.08+5;
//        System.out.printf("Your grand total is %.2f ",total_price);



        //Problem 2
//        System.out.print("Enter the distance: ");
//        int distance = scanner.nextInt();
//
//        double fuel_per_100km = 8.5;
//        double price_per_litre = 12500;
//
//        double fuel_needed = (distance / 100.0) * fuel_per_100km;
//        double cost = fuel_needed * price_per_litre;
//
//        System.out.print("The total is " + cost + " UZS");




         // Problem 3
//
//        System.out.print("Enter the seconds seconds: ");
//            int n=scanner.nextInt();
//            int hours=n/3600;
//            int remaining=n%3600;
//            int minutes=remaining/60;
//            int sec_remaining=remaining%60;
//            int seconds=sec_remaining%60;
//
//            System.out.print(hours+" hours,"+minutes+" minutes,"+seconds+" seconds");

        //Problem 4

//        System.out.print("Enter your age: ");
//        int age=scanner.nextInt();
//
//        if(age>0&&age<=12){
//            System.out.print("$7");
//        }
//
//        else if(age>13&&age<=17){
//            System.out.print("$10");
//        }
//
//        else if(age>=18&&age<=64){
//            System.out.print("$15");
//        }
//
//        else
//            System.out.print("$10");

//Problem 5

//        System.out.println("Enter a year");
//        int year=scanner.nextInt();
//        if(year%400==0){
//            System.out.print("It is a leap year ");
//        }
//        else if (year%4==0&&year%100!=0){
//            System.out.print("It is a leap year");
//        }
//
//        else
//            System.out.print("It is not a leap year");

        //Problem 6
//        double weight=scanner.nextDouble();
//        double cost=0;
//        if(weight<2){
//            System.out.print("$5.00");
//        }
//
//        else if(weight>=2&&weight<=10){
//            System.out.print("$10.00");
//        }
//
//        else
//            cost=10+(weight-10)*2;
//        System.out.print(cost);




//        //Problem 7
//        int pin_code = 1111;
//        int attempt = 0;
//
//        while (attempt < 3) {
//            System.out.print("Enter the password: ");
//            int password = scanner.nextInt();
//
//            if (password == pin_code) {
//                System.out.println("Access granted");
//                break;
//            } else {
//                attempt++;
//                System.out.println("Try again");
//            }
//        }
//
//        if (attempt == 3) {
//            System.out.println("Account locked");
//        }
//


        //Problem 8
//        System.out.print("Enter the amount of the population ");
//        double population=scanner.nextInt();
//        double target=2*population;
//        int years=0;
//        while(population<target){
//   years++;
//   population=population*1.05;
//
//   System.out.println("Year "+years+" : "+population);
//        }
//
//        System.out.print("It will take "+years+" to double");



        //Problem 9
//
//        for(int i=0; i<=50; i++){
//            if(i%3==0&&i%3==0){
//                System.out.print("FizzBuzz");
//            }
//            else if(i%3==0){
//                System.out.print("Fizz");
//            }
//
//            else if(i%5==0){
//                System.out.print("Buzz");
//            }
//
//            else {
//                System.out.print(i);}
//
//            if(i<50){
//                System.out.print(",");
//            }
//        }


        //Problem 10
//        double deposit = 1000;
//        double balance = deposit;
//
//        System.out.print("Input years: ");
//        int years = scanner.nextInt();
//
//        for (int i = 1; i <= years; i++) {
//            balance = balance + (balance * 0.05);
//            System.out.println("Year " + i + ": " + balance);
//        }

    }
}
