import java.util.Scanner;
public class PractiseArrays {
    public static void main(String[] args) {
        //Practise №1
        int[] leftVals = {10, 25, 225, 11, 55, 78, 20, 30, 23, 56};
        int sumOdd = 0;
        for (int i = 0; i < leftVals.length; i++) {
            System.out.println(leftVals[i]);
            if (leftVals[i] % 2 != 0) {
                sumOdd += leftVals[i];
            }
        }
        System.out.println(sumOdd);

//Practise№2
        int[] anyNum = {67, 56, 73, 57, 49, 23};
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter your value");
        int yourValue = scanner.nextInt();
        int foundValue = -1;
        for (int i = 0; i < anyNum.length; i++) {
            if (yourValue == anyNum[i]) {
                foundValue = i;
            }
        }
        if (foundValue != -1) {
            System.out.println("Your value has been found:" + foundValue);
        } else {
            System.out.println("There is not your number in massive");

        }

        //Practise№3
        int[] originalArray = {46, 56, 32, 55, 76, 88};
        int[] emptyNumbers = new int[6];
        for (int i = 0; i < originalArray.length; i++) {
            emptyNumbers[i]=originalArray[i] ;
            System.out.println("Here is your new Array"+emptyNumbers[i]);
        }
        //Practise№4
        System.out.println("What size of array do you want?");
        int arraySize= scanner.nextInt();
        int[] yourArray= new int[arraySize];
        System.out.println("Please enter values of your array");
        for(int i=0;i<yourArray.length;i++){
            yourArray[i]= scanner.nextInt();}

        for(int currentVal:yourArray){
            System.out.println(currentVal);
        }


    //Practise№5
        String[] questions= new String[3];
        scanner.nextLine();
        System.out.println("What is your favorite food?");
        questions[0]=scanner.nextLine();
        System.out.println("What is your favorite colour");
        questions[1]=scanner.nextLine();
        System.out.println("What is your favorite animal?");
        questions[2]=scanner.nextLine();
        for(String val: questions){
            System.out.println(val);
        }



    }}






