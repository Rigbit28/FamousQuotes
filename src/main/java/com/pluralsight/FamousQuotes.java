package com.pluralsight;
import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {




        String[] quotes = {
                "The only thing we have to fear is fear itself. – Franklin D. Roosevelt",
                "I think, therefore I am. – René Descartes",
                "That's one small step for man, one giant leap for mankind. – Neil Armstrong",
                "In the middle of difficulty lies opportunity. – Albert Einstein",
                "To be, or not to be, that is the question. – William Shakespeare",
                "The unexamined life is not worth living. – Socrates",
                "Stay hungry, stay foolish. – Steve Jobs",
                "The journey of a thousand miles begins with a single step. – Lao Tzu",
                "That which does not kill us makes us stronger. – Friedrich Nietzsche",
                "Life is what happens when you're busy making other plans. – John Lennon"
        };
        Scanner myScanner= new Scanner(System.in);
        boolean goodValue = true;

        do {
        System.out.println("Choose quote 1-10");
        int userChoice;
        try {
            userChoice = myScanner.nextInt();
            System.out.println(quotes[userChoice - 1]);
        } catch (IndexOutOfBoundsException e ){
            System.out.println("this number does not exist");
            continue;;
        }
            System.out.println("Want another quote?: True or False");
        boolean badValue = myScanner.nextBoolean();

        if (userChoice){
            badValue = false;

        }





        } while (goodValue);



    }
}
