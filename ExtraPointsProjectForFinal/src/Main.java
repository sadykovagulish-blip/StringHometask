import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        String[] words = {"JAVA", "LINEAR", "CALCULUS", "RUSSIAN", "ENGLISH"};
        Random name = new Random();
        int randomIndex = name.nextInt(words.length);
        String secretWords = (words[randomIndex]);
        boolean[] revealed = new boolean[secretWords.length()];
        int score = 0;
        int attempts = 6;
        Scanner scanner = new Scanner(System.in);
        boolean isWon = false;
        String guessedLetters = "";
        while (attempts > 0 && isWon == false) {
            System.out.print("Word: ");
            for (int i = 0; i < secretWords.length(); i++) {
                if (revealed[i] == true) {
                    System.out.print(secretWords.charAt(i) + " ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
            System.out.println("Attempts: " + attempts);
            System.out.println("Score " + score);
            System.out.println("Try to guess a letter(it have to be capital)");
            String yourLetter = scanner.next();
            if (yourLetter.length() != 1 || yourLetter.charAt(0) < 'A'||yourLetter.charAt(0)>'Z') {
                System.out.println("Input Error.Please try again");
                continue;
            }
            if (guessedLetters.contains(yourLetter)) {
                System.out.println("Please try another letter.You have already entered this letter");
                continue;
            }
            guessedLetters += yourLetter;
            boolean found = false;
            for (int i = 0; i < secretWords.length(); i++)
                if (secretWords.charAt(i) == (yourLetter.charAt(0))) {
                    revealed[i] = true;
                    score += 10;
                    found = true;
                }

            if (found == true) {
                System.out.println("Correct");
            } else {
                attempts--;
                System.out.println("Wrong letter try again.You have: " + attempts + "attempts");
            }
            boolean allOpen=true;
            for(int i=0;i<revealed.length;i++){
                if(revealed[i]==false){
                    allOpen=false;
                    break;
                }
            }
            if(allOpen==true){
                isWon=true;
            }
        }
        if(isWon==true){
            System.out.println("Congratulations.You won this game(and waste your time.Here is your secret word:"+secretWords);
            System.out.println(" Here are your scores:"+score);
        }
        else{
            System.out.println("You lost this game.Here is your secret word"+secretWords);
            System.out.println(" Here are your scores:"+score);
        }
    }
}