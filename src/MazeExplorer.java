import java.util.Scanner;
public class MazeExplorer {
    public static void printMaze(int [][] maze, int playerRow, int playerCol){

        for (int i = 0; i < maze.length; i++){
            for (int j = 0; j < maze[i].length; j++){
                if (i == playerRow && j == playerCol){
                    System.out.print("P ");
                }
                else if (maze[i][j] == 1){
                    System.out.print("# ");
                } else if (maze[i][j] == 0) {
                    System.out.print(". ");
                } else if (maze[i][j] == 2) {
                    System.out.print("E ");
                }else {
                    System.out.print("? ");
                }

            }
            System.out.println();
        }
    }
    public static boolean inBounds(int[][] maze, int r, int c){
        if (r >= 0 && r < maze.length && c >= 0 && c < maze[0].length){
            return true;
        }
        return false;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int [][] maze = {
                {1,1,1,1,1},
                {1,0,0,0,1},
                {1,0,1,0,1},
                {1,0,0,2,1},
                {1,1,1,1,1}
        };

        int playerRow = 1;
        int playerCol = 1;
        int moves = 0;

        while (true){
            printMaze(maze, playerRow, playerCol);
            System.out.print("Move: ");
            String cmd = sc.nextLine().trim().toLowerCase();

            if (cmd.equals("exit")){
                System.out.println("Good luck\n" + "Moves: " + moves);
                break;
            }

            int newRow = playerRow;
            int newCol = playerCol;

            if (cmd.equals("up")){
                newRow--;
            } else if (cmd.equals("down")) {
                newRow++;
            } else if (cmd.equals("left")) {
                newCol--;
            } else if (cmd.equals("right")) {
                newCol++;
            }else{
                System.out.println("Invalid command. Use up, down, left, right.");
                continue;
            }

            if (!inBounds(maze, newRow, newCol)){
                System.out.println("You can't leave the maze!");
                continue;
            } else if (maze[newRow][newCol] == 1) {
                System.out.println("There is a wall!");
                continue;
            }

            playerRow = newRow;
            playerCol = newCol;
            moves++;

            if (maze[newRow][newCol] == 2){
                System.out.println("Congratulations you are WIN\n" + "Moves: " + moves + "\nGood luck!");
                break;
            }


        }

    }
}
