import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //Task11home
        int sum=0;
      int[] array={1,2,3,4,5,6,7,8};
      for(int i=0;i< array.length;i++){
        if(i%2!=0) {
            sum+=array[i];}
      }
      System.out.println("Sum of odd values: "+sum);

      //Task12home
        System.out.println(" ");
        Scanner scanner = new Scanner(System.in);
        int count=0;
        int[] emptyArray=new int[10];
        for(int i=0;i< emptyArray.length;i++){
            System.out.println("Please enter array values");
            emptyArray[i]=scanner.nextInt();
            if(emptyArray[i]%3==0){
                count++;
            }
        }
        System.out.println("There are "+count+" numbers that divides by 3, and zeros");
        System.out.println(" ");
        //Task13home
        int[] eightIntegers={1,2,3,4,5,6,7,8};
        System.out.println("Please enter your value");
        int yourVal= scanner.nextInt();
        boolean found=false;
        for(int i=0;i< eightIntegers.length;i++){
            if(yourVal==eightIntegers[i]){
                found=true;
               System.out.println("Your number index is "+i);
               break;
            }}
        if(found==false){
                System.out.println("There is not this kind of value in the array ");
            }
        System.out.println(" ");



        //Task14home
        System.out.println("Please enter limit");
        int limit= scanner.nextInt();
        int[] sevenIntegers={1,2,3,4,5,6,7};
        for(int i=0;i< sevenIntegers.length;i++){
            if(sevenIntegers[i]>limit){
                sevenIntegers[i]=limit;
            }
        }
        System.out.println("Updated Array: ");
        for(int i=0;i< sevenIntegers.length;i++){
            System.out.print(sevenIntegers[i]+" ");
            System.out.print(" ");
        }



        //Task15home
        System.out.println(" ");
        System.out.println(" ");
        double average=0;
        double total=0;
        int[] itemPrice={15,13,80,90,25};
        for(int i=0;i<itemPrice.length;i++){
            total+=itemPrice[i];
        }
        average=total/itemPrice.length;

        System.out.println("Total: "+total);
        System.out.println("Average: "+average);



        //Task16home
        System.out.println(" ");
        System.out.println(" ");
        int passed=0;
        int[] scoresArray=new int[6];
        for(int i=0;i< scoresArray.length;i++) {
            System.out.println("Please enter your score from 0 to 100 ");
            int validation = scanner.nextInt();
            while (validation < 0 || validation > 100) {
                System.out.println("Input error ");
                System.out.println("Please enter your score from 0 to 100 again ");
                validation = scanner.nextInt();
            }
            scoresArray[i] = validation;
        }


        for(int i=0;i< scoresArray.length;i++){
            if(scoresArray[i]>=60){
                passed++;
            }
        }
        System.out.println(" ");
        System.out.println("Passed: "+passed);


        //task17home
        System.out.println(" ");
        System.out.println("Original Array: ");
        int[] sixIntegers={1,2,3,4,5,6};
        int[] doubleArray=new int[6];
        for(int i=0;i<sixIntegers.length;i++){
            System.out.print(sixIntegers[i]+" ");
        }
        for(int i=0;i< sixIntegers.length;i++){
            doubleArray[i]=sixIntegers[i]*2;
        }
        System.out.println(" ");
        System.out.println("Double Array: ");
        for(int i=0;i< doubleArray.length;i++){
            System.out.print(doubleArray[i]+" ");
        }
//Task18home
        System.out.println(" ");
        int match=0;
int[] firstArray={1,2,3,4,5,6};
int[] secondArray={1,2,3,7,8,6};
for(int i=0;i< firstArray.length;i++){
    if(firstArray[i]==secondArray[i]){
           match++;
        }
    }

        System.out.println(" ");
System.out.println("Matches:"+match);



//Task19home
        System.out.println(" ");
        System.out.println(" ");
int[][] threeMatrix={
        {1,2,3},
        {4,5,6},
        {7,8,9}
};

for(int i=0;i< threeMatrix.length;i++){
   int sum2=0;
    for(int j=0;j< threeMatrix.length;j++){
        sum2+=threeMatrix[i][j];}
        System.out.println("Sum of each row: "+sum2);
    System.out.println(" ");}

//Task20home
        System.out.println(" ");
        int[][] threeFour={
                {1,2,3,4},
                {5,6,7,8},
                {9,4,5,6}};
        for(int i=0;i< threeFour.length;i++) {
            int largest = 0;
            for (int j = 0; j < threeFour[i].length; j++) {
                if (threeFour[i][j] > largest) {
                    largest = threeFour[i][j];
                }}
            System.out.println(" ");
                System.out.println("The largest num in each row is " + largest);
        }

    }}
