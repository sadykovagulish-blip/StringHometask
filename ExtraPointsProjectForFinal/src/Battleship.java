import java.util.Scanner;
import java.util.Random;

public class Battleship {
    public static void main(String[] args) {
        char hit='X';
        char miss='O';
        System.out.println("Legend: ~ = water, S = ship, X = hit, O = miss");
        char[][] emptyArray = new char[10][10];
        char[][] computerArray = new char[10][10];
        int yourShips = 3;
        int computerShips = 3;
        Scanner scanner = new Scanner(System.in);
        Random compShip = new Random();
        int shots = 0;
        System.out.println(" ");
        System.out.println("Your map: ");
        for (int i = 0; i < emptyArray.length; i++) {
            System.out.println(" ");
            for (int j = 0; j < emptyArray.length; j++) {
                System.out.print(emptyArray[i][j] = '~');
                System.out.print(' ');
            }
        }

        System.out.println(' ');
        System.out.println(" ");
        System.out.println("Computers map: ");
        for (int c = 0; c < computerArray.length; c++) {
            System.out.println(" ");
            for (int k = 0; k < computerArray.length; k++) {
                System.out.print(computerArray[c][k] = '~');
                System.out.print(' ');
            }
        }
        int placed = 0;
        while (placed != 3) {
            System.out.println(' ');
            System.out.println(' ');
            System.out.println("Please enter your ships' coordinate(row): ");
            int shipRow = scanner.nextInt();
            System.out.println("Please enter your ships' coordinate(column): ");
            int shipCol = scanner.nextInt();
            if (shipRow < 10 && shipRow >= 0 && shipCol < 10 && shipCol >= 0 && emptyArray[shipRow][shipCol] == '~') {
                emptyArray[shipRow][shipCol] = 'S';
                System.out.println(" ");
                System.out.println("Your map: ");
                placed++;
                for (int i = 0; i < emptyArray.length; i++) {
                    System.out.println(" ");
                    for (int j = 0; j < emptyArray.length; j++) {
                        System.out.print(emptyArray[i][j]);
                        System.out.print(' ');
                    }
                }
            } else {
                System.out.println("Input error");
            }
        }
        placed = 0;
        while (placed != 3) {
            int randomIndexRow = compShip.nextInt(computerArray.length);
            int randomIndexCol = compShip.nextInt(computerArray.length);
            if (computerArray[randomIndexRow][randomIndexCol] == '~') {
                computerArray[randomIndexRow][randomIndexCol] = 'S';
                placed++;

            }
        }
        while (yourShips != 0 && computerShips != 0) {
            System.out.println("Computer's map");
            for (int g = 0; g < computerArray.length; g++) {
                System.out.println(" ");
                for (int a = 0; a < computerArray.length; a++) {
                    if (computerArray[g][a] == 'S') {
                        System.out.print('~' + " ");
                    } else {
                        System.out.print(computerArray[g][a] + " ");
                    }
                }
            }
            System.out.println(" ");
            System.out.println("Your map ");
            for(int l=0;l< emptyArray.length;l++){
                System.out.println(" ");
                for(int m=0;m< emptyArray.length;m++){
                    System.out.print(emptyArray[l][m]+" ");
                }
            }
            System.out.println(" ");
            System.out.println("Try to guess coordinates of computer's ships(Row)");
            int guessCordRow= scanner.nextInt();
            System.out.println("Try to guess coordinates of computer's ships(Column)");
            int guessCordColumn= scanner.nextInt();
            if(guessCordRow<computerArray.length&&guessCordColumn<computerArray.length&&guessCordColumn>=0&&guessCordRow>=0&&computerArray[guessCordRow][guessCordColumn]!=hit&&computerArray[guessCordRow][guessCordColumn]!=miss){
                if(computerArray[guessCordRow][guessCordColumn]=='S'){
                    computerArray[guessCordRow][guessCordColumn]=hit;
                    System.out.println("Hit!");
                    shots++;
                    computerShips--;
                }
                else{
                    computerArray[guessCordRow][guessCordColumn]=miss;
                    System.out.println("Miss!");
                    shots++;
                }
            }
            else{
                System.out.println("Input error.Please try again!");
                continue;
            }
            if(computerShips!=0) {
                guessCordRow = compShip.nextInt(computerArray.length);
                guessCordColumn = compShip.nextInt(computerArray.length);
                while (emptyArray[guessCordRow][guessCordColumn]==hit||emptyArray[guessCordRow][guessCordColumn]==miss) {
                    guessCordRow = compShip.nextInt(computerArray.length);
                    guessCordColumn = compShip.nextInt(computerArray.length);}
                    if(emptyArray[guessCordRow][guessCordColumn]=='S'){
                        emptyArray[guessCordRow][guessCordColumn]='X';
                        System.out.println("Your ships were destroyed");
                        yourShips--;
                    }
                    else if(emptyArray[guessCordRow][guessCordColumn]!='S'){
                        emptyArray[guessCordRow][guessCordColumn]='O';
                    }


            }}
            if(yourShips==0){
                System.out.println("You lost this game");
            }
            else{
                System.out.println("You won this game!");}
                System.out.println("Your shots: "+shots);



}}