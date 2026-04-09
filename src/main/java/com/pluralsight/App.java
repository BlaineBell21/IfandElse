package com.pluralsight;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        System.out.println("Welcome to USAA Bank.");
        Scanner input = new Scanner(System.in);

        String username = "Blaine";
        int currentBalance = 123450;

            System.out.printf("Please enter your username.: ");
            String enteredName = input.nextLine();
        if (enteredName.equals(username)){

            int pincode = 1234;

            int pincodeAttempts = 3;

            while (pincodeAttempts > 0) {
                System.out.println("Please enter your pincode.");
                int enteredPincode = input.nextInt();
                input.nextLine();

                if (enteredPincode == pincode) {
                    int optionBalance = 1;
                    int optionWithdraw = 2;
                    int optionDeposit = 3;
                    int optionPincode = 4;
                    int optionExit = 5;

                    System.out.println("Welcome " + enteredName + " access granted.");
                    System.out.println("Pick an option:");
                    System.out.println("1. Balance");
                    System.out.println("2. Withdraw 100 dollars");
                    System.out.println("3. Deposit 100 dollars");
                    System.out.println("4. Change pincode.");
                    System.out.println("5. Exit");
                    int enteredOption = input.nextInt();

                    if (enteredOption == optionBalance) {
                        System.out.println("Your current balance is " + currentBalance);
                    } else if (enteredOption == optionWithdraw) {
                        currentBalance = currentBalance - 100;
                        System.out.println(currentBalance);
                    } else if (enteredOption == optionDeposit) {
                        currentBalance = currentBalance + 100;
                        System.out.println(currentBalance);
                    } else if(enteredOption == optionPincode) {
                        System.out.println("Please type in your desired pincode: ");
                        int newPincode = input.nextInt();
                        pincode = newPincode;
                    }else if (enteredOption == optionExit) {
                        System.out.print("Thank you for using USAA Bank. Goodbye.");
                        break;
                    }
                } else {
                    System.out.println("Inccorect PIN.");
                    pincodeAttempts--;
                    System.out.printf("You have " + pincodeAttempts + " attempts left.");
                }


            }
            input.close();
        } else {
            System.out.print("Incorrect username.");
        }*/


        /*To practice with more conditions:
        Make your own cooler version of this one:

        boolean noGirlfriend = true; // just for fun demo

// 💰 Your life + money status
        if (balance == 0 && noGirlfriend) {
            System.out.println("💀 Bro... you're broke AND single. Time to grind HARD!");
        }
        else if (balance == 0) {
            System.out.println("💸 You're broke... but at least you're not alone ❤️");
        }
        else if (balance < 100 && noGirlfriend) {
            System.out.println("😬 Low balance and single... focus on leveling up!");
        }
        else if (balance < 100) {
            System.out.println("😬 Careful! Your balance is low, but at least you’ve got company.");
        }
        else if (balance >= 5000 && !noGirlfriend) {
            System.out.println("💎 Wealthy AND taken? You're winning at life!");
        }
        else if (balance >= 2000) {
            System.out.println("🤑 You're rich! Drinks on you tonight!");
        }
        else if (balance >= 1000 && noGirlfriend) {
            System.out.println("💪 Good money! Now maybe invest in your social life 😄");
        }
        else {
            System.out.println("😎 You're doing fine. Keep it up!");
        }
    }
}