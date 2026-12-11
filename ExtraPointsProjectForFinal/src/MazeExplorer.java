import java.util.Scanner;

public class MazeExplorer {
    public static void main(String[] args) {
        int playerLocRow = 1;
        int playerLocColumn = 2;
        int moves = 0;
        Scanner scanner = new Scanner(System.in);
        int[][] mazePlay = {
                {1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1},
                {1, 0, 1, 0, 0},
                {1, 0, 2, 0, 1},
                {1, 1, 1, 1, 1}};

        System.out.println("Legend: #wall, .path, E exit, P player");
        while (mazePlay[playerLocRow][playerLocColumn] != 2) {
            int nextRow = playerLocRow;
            int nextCol = playerLocColumn;
            for (int i = 0; i < mazePlay.length; i++) {
                System.out.println(" ");
                for (int j = 0; j < mazePlay.length; j++) {
                    if (i == playerLocRow && j == playerLocColumn) {
                        System.out.print(" P");
                    } else if (mazePlay[i][j] == 1) {
                        System.out.print(" #");
                    } else if (mazePlay[i][j] == 2) {
                        System.out.print(" E");

                    } else {
                        System.out.print(" .");
                    }
                }
            }
            System.out.println(" ");
            System.out.println(" ");
            System.out.println("Moves: " + moves);
            System.out.println("Please choose where to move(up,down,left,right) or Exit");
            String yourAns = scanner.next();

            if (yourAns.contains("Exit")) {
                System.out.println("Bye please be careful with your time");
                break;
            }
            switch (yourAns) {
                case "up":
                    nextRow -= 1;
                    break;
                case "down":
                    nextRow += 1;
                    break;
                case "left":
                    nextCol -= 1;
                    break;
                case "right":
                    nextCol += 1;
                    break;
                default:
                    System.out.println("Input error");
                    continue;
            }
            if (nextCol >= 0 && nextRow >= 0 && nextCol < mazePlay.length && nextRow < mazePlay.length && mazePlay[nextRow][nextCol] != 1) {

                playerLocRow = nextRow;
                playerLocColumn = nextCol;
                moves++;
            } else {
                System.out.println("You can not go there");
            }

        }
        if (mazePlay[playerLocRow][playerLocColumn] == 2) {
            System.out.println("Congratulations you have enough brain skills to win ");
            System.out.println("Moves: " + moves);
        }
    }


}










