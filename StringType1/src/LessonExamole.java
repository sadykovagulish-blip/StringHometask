import java.util.Scanner;

public class LessonExamole {
    public static void main(String[] args) {
        String word = "java";
        System.out.println((word.length()));
        System.out.println((word.charAt(0)));
        System.out.println((word.charAt(3)));
        System.out.println((word.charAt(1)));


        System.out.println(" ");
        String text = " Hello Java ";
        System.out.println(text.length());
        System.out.println(text.trim());
        System.out.println(text.toLowerCase());
        System.out.println(text.toUpperCase());


        System.out.println(" ");
        String a = "Java";
        String b = "JAVA";

        System.out.println(a.equals(b));
        System.out.println(a.equalsIgnoreCase(b));

        System.out.println(" ");
        String text1 = "Java Programming";
        System.out.println(text1.contains("Java"));
        System.out.println(text1.indexOf("a"));
        System.out.println(text1.lastIndexOf("a"));
        System.out.println(text1.startsWith(("Java")));


        System.out.println(" ");
        String word1 = "Hello";
        System.out.println(word1.substring(1, 4));


        String text2 = "Java is fun";
        System.out.println(text2.replace("Java", "Coding"));
    }}
