import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Quiz 1");
        Scanner scanner = new Scanner(System.in);


        {
            System.out.println("--".repeat(10));
            System.out.println("Question 1: Write a Java program that accept three numbers from the user and print the largest number .\n");

            System.out.print("Enter the first number: ");
            int firstNumber = scanner.nextInt();
            System.out.print("Enter the second number: ");
            int secondNumber = scanner.nextInt();
            System.out.print("Enter the third number: ");
            int thirdNumber = scanner.nextInt();

            if (firstNumber > secondNumber && firstNumber > thirdNumber) {
                System.out.println(firstNumber + " is the bigger one");
            } else if (secondNumber > firstNumber && secondNumber > thirdNumber) {
                System.out.println(secondNumber + " is the bigger one");
            } else {
                System.out.println(thirdNumber + " is the bigger one");
            }
        }

        scanner.nextLine();

        {
            System.out.println("--".repeat(10));
            System.out.println("Question 2: Write a Java program that accept a String and a number from the user, then print the character at the given index( the number).\n");
            System.out.print("Enter a String: ");
            String word = scanner.nextLine();
            System.out.print("Enter a number between 0-" + (word.length() - 1) + ": ");
            int index = scanner.nextInt();

            if (index <= word.length()) {
                System.out.println(word.charAt(index));
            } else {
                System.out.println("Invalid number");
            }
        }

        {

            System.out.println("--".repeat(10));
            System.out.println("Question 3: Write a Java program that allows the user to enter numbers repeatedly until they choose to stop, then displays the total sum of all entered numbers.\n");

            int userNumber = 0;
            int sum = 0;

            while (userNumber != -1) {
                sum += userNumber;
                System.out.print("Enter a number to sum or -1 to exit. ");
                userNumber = scanner.nextInt();
            }
            System.out.println("Total is " + sum);
        }

        {
            System.out.println("--".repeat(10));
            System.out.println("Question 4: Write a Java program to determine whether each number in a given array is positive or negative.\n");
            int[] numbers = {10, -21, 30, 31, -25};

            for (int number : numbers) {
                if (number > 0) {
                    System.out.println(number + " is positive");
                } else if (number < 0) {
                    System.out.println(number + " is negative");
                } else { // in case of zero
                    System.out.println(number + " is zero");
                }
            }
        }

        {
            System.out.println("--".repeat(10));
            System.out.println("Question 5: Write a Java program to find the shortest word in a given array of strings.\n");
            String[] words = {"Tuwaiq" , "Bootcamp" , "Student" , "JAVA"};
            String shortestWord = words[0];

            for (String word : words) {
                if (word.length() < shortestWord.length()) {
                    shortestWord = word;
                }
            }
            System.out.println(shortestWord);
        }

    }
}