import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Tasks from 1-6

        //Task1
        System.out.println(" ");
        System.out.println("Please enter your name(TASK1) ");
        Scanner scanner = new Scanner(System.in);
        String yourName = scanner.next();
        System.out.println("Length of your name:" + yourName.length());
        System.out.println(yourName.charAt(0) + " " + yourName.charAt(yourName.length() - 1));
        System.out.println(yourName.toUpperCase());


        //Task2
        scanner.nextLine();
        System.out.println(" ");
        System.out.println("Please enter your username.It should contain at least 5 characters(TASK2)");
        String userName = scanner.nextLine();

        if (userName.length() < 5 || userName.contains(" ")) {
            System.out.println("Input error ");
        } else {
            System.out.println(userName);
        }
//Task3
        System.out.println(" ");
        System.out.println("Please enter your email(TASK3) ");
        String email = scanner.next();
        if (email.endsWith("@university.edu")) {
            System.out.println("Your email ends with appropriate words");
        } else {
            System.out.println("Input error ");
        }
//Task4
        System.out.println(" ");
        System.out.println("Please enter your Name(TASK4) ");
        String name = scanner.next();
        System.out.println("Please enter your Last name ");
        String surName = scanner.next();
        System.out.println("Your initials: " + name.charAt(0) + "." + surName.charAt(0) + ".");

//Task5
        scanner.nextLine();
        System.out.println(" ");
        System.out.println("Please enter  sentence with word Java(TASK5)");
        String javaVar = scanner.nextLine();
        System.out.println(javaVar.replace("Java", "Programming"));


        //Task6
        System.out.println(" ");
        System.out.println("Please enter a word that contains more than 4 characters(TASK6)");
        String fourVar = scanner.next();
        if (fourVar.length() < 4) {
            System.out.println("Input Error ");
        } else {
            System.out.println(fourVar.substring(0, 3) + " " + fourVar.substring(fourVar.length() - 2));
        }

        //Task7
        scanner.nextLine();
        System.out.println(" ");
        System.out.println("Please enter your word(TASK7)");
        int vowCount = 0;
        String vowels = scanner.next();
        vowels = vowels.toLowerCase();
        for (int i = 0; i < vowels.length(); i++) {
            if ('a' == vowels.charAt(i) || 'e' == vowels.charAt(i) || 'u' == vowels.charAt(i) || 'i' == vowels.charAt(i) || 'o' == vowels.charAt(i)) {
                vowCount++;
            }
        }
        System.out.println("Amount of Vowels: " + vowCount);

        //Task8
        scanner.nextLine();
        System.out.println(" ");
        System.out.println("Please enter your word with digits(TASK8)");
        int digitCount = 0;
        String digits = scanner.nextLine();
        for (int i = 0; i < digits.length(); i++) {
            if (Character.isDigit(digits.charAt(i))) {
                digitCount++;
            }
        }
        System.out.println("Amount of digits in your word: " + digitCount);

        //Task9
        System.out.println(" ");
        System.out.println("Please enter your word(TASK9)");
        String reverseWord = scanner.next();
        String reversed = "";
        for (int i = reverseWord.length() - 1; i >= 0; i--) {
            reversed += reverseWord.charAt(i);
        }
        System.out.println(reversed);


        //Task10
        System.out.println(" ");
        System.out.println("Please enter your word(TASK10)");
        String reverseWor = scanner.next();
        String reversed1 = "";
        for (int i = reverseWor.length() - 1; i >= 0; i--) {
            reversed1 += reverseWor.charAt(i);
        }
        System.out.println(reversed1.equalsIgnoreCase(reverseWor));

        //Task11
        scanner.nextLine();
        System.out.println(" ");
        System.out.println("Please enter your sentence(TASK11)");
        String yourWord = scanner.nextLine();
        int wordCount = 0;
        for (int i = 0; i < yourWord.length(); i++) {
            if (yourWord.charAt(i) != ' ' && (i == 0 || yourWord.charAt(i - 1) == ' ')) {
                wordCount++;
            }
        }

        System.out.println("Words amount in your sentence: " + wordCount);


        //Task12
        System.out.println(" ");
        System.out.println("Please enter your word(TASK12)");
        String mostCommon = scanner.next();
        int commonChar = 0;
        char commWord = mostCommon.charAt(0);
        for (int i = 0; i < mostCommon.length(); i++) {
            int currentCount = 0;
            for (int j = 0; j < mostCommon.length(); j++) {
                if (mostCommon.charAt(i) == mostCommon.charAt(j)) {
                    currentCount++;
                }
            }
            if (currentCount > commonChar) {
                commonChar = currentCount;
                commWord = mostCommon.charAt(i);
            }
        }
        System.out.println("Most frequent character: " + commWord);

        //Homework
        //Task1
        scanner.nextLine();
        System.out.println(" ");
        System.out.println("Please create your own password.It must have digit ,and lower,upper case(HOMET1)");
        String ownPass = scanner.nextLine();
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        for (int i = 0; i < ownPass.length(); i++) {
            if (Character.isDigit(ownPass.charAt(i))) {
                hasDigit = true;
            }
            if (Character.isUpperCase(ownPass.charAt(i))) {
                hasUpper = true;
            }
            if (Character.isLowerCase(ownPass.charAt(i))) {
                hasLower = true;
            }
        }
        if (ownPass.length() >= 8 && hasDigit == true && hasLower == true && hasUpper == true) {
            System.out.println("Your password is saved");
        } else {
            System.out.println("Input Error");
        }
//Task2
        System.out.println(" ");
        System.out.println("Please create your word(Homet2)");
        String wordChange = scanner.next();
        wordChange = wordChange.toUpperCase();
        String encoded = "";
        for (int i = 0; i < wordChange.length(); i++) {
            char ch = wordChange.charAt(i);
            if (ch == 'Z') {
                encoded += 'A';
            } else {
                encoded += (char) (ch + 1);
            }
        }
        System.out.println("(Your updated word: " + encoded);

//Task3
        System.out.println(" ");
        System.out.println("Please create your word(Homet3)");
        String freqWord = scanner.next();
        for (int i = 0; i < freqWord.length(); i++) {
            boolean alreadyCounted = false;
            for (int k = 0; k < i; k++) {
                if (freqWord.charAt(i) == freqWord.charAt(k)) {
                    alreadyCounted = true;
                    break;
                }}
                if (alreadyCounted==true){
                    continue;

            }
            int howOften = 0;
            for(int j=0;j<freqWord.length();j++){
                if(freqWord.charAt(j)==freqWord.charAt(i)){
                    howOften++;
                }
            }
            System.out.print(freqWord.charAt(i)+":"+howOften+",");
        }


    }
}


