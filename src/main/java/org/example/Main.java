package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Write a Java program that prompts the user to enter their age and then prints a
//        message to the console that tells them how many years they have until they are
//        100 years old.
//        Your program should:
//            ● Take in an age from the user.
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter your age: ");
        int age = input.nextInt();

//            ● Calculate the years left until they are 100 years old.

        int yearsLeft = 100 - age;

//            ● Return a message to tell the user how many years they have until they are 100

        System.out.println("You have " + yearsLeft + " years until you are 100!");

    }
}