package org.example;
import  java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner ;
        int Age;
        int years_to_100 ;


        System.out.printf("welcome to the age calculator!");
        scanner = new Scanner(System.in);
        System.out.println("Enter your age: ");
        Age = scanner.nextInt();
        years_to_100 = 100- Age;
        System.out.println("Your are  " + years_to_100 + " Years away to be 100 !");

            }
}