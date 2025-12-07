import entities.Animal;
import entities.BankAccount;
import entities.Dog;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static void main(){

        //Task 1
        getUserAge();

        //Task 2
        fillArrayAndFindMaxMinAverage();

        //Task 3
        System.out.print("Please enter text: ");
        String s = getText();
        System.out.print("Cleaned text: " + cleanText(s));
        System.out.println();

        //Task 4
        Animal animal = new Dog();
        animal.sound();

        //Task 5
        BankAccount account = new BankAccount();
        account.setAccountNumber("ABC1576");
        account.setBalance(500);

        System.out.print("Enter deposit amount: ");
        double deposit = getNumber();
        account.deposit(deposit);

        System.out.print("Enter withdraw amount: ");
        double withdraw = getNumber();
        account.withdraw(withdraw);

        System.out.print("Your balance is: " + account.getBalance());

    }

    private static String cleanText(String s){
        if(s==null) return s;
        s = s.trim().toLowerCase();
        s = s.replaceAll("[0-9]","");
        s = s.replaceAll("\\s+"," ");
        return s;
    }

    private static void fillArrayAndFindMaxMinAverage() {
        double[] numbers = new double[5];
        for(int i = 0; i < numbers.length; i++){
            System.out.print("Please enter number: ");
            numbers[i] = getNumber();
        }
        double average = 0;
        double min = numbers[0];
        double max = -1;
        for(double number : numbers){
            if(number > max) max = number;
            if(number < min) min = number;
            average += number;
        }
        average /= numbers.length;
        System.out.println("Average is " + average);
        System.out.println("Max is " + max);
        System.out.println("Min is " + min);
    }

    private static void getUserAge() {
        System.out.print("Please enter your age: ");
        int age = (int)getNumber();
        if(age < 18) System.out.println("You are underage");
        else if(age > 18 && age < 65) System.out.println("Adult");
        else if(age > 65) System.out.println("Senior");
    }

    private static double getNumber() {
        Scanner sc = new Scanner(System.in);
        while(true){
            try{
                return sc.nextDouble();
            }
            catch(InputMismatchException e){
                System.out.print("Please enter a number: ");
                sc.next();
            }
        }
    }

    private static String getText() {
        Scanner sc = new Scanner(System.in);
        return sc.nextLine();
    }
}
