import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static int[][] xoBoard = {
            {-1, -1, -1},
            {-1, -1, -1},
            {-1, -1, -1}
    };
    static String XOBoard =
                    "\t \t" + "|" + "\t \t" + "|" + "\t \t\n" +
                    "\tA\t" + "|" + "\tB\t" + "|" + "\tC\t\n" +
                    "\t \t" + "|" + "\t \t" + "|" + "\t \t\n" +
                    "---------------------------\n" +
                    "\t \t" + "|" + "\t \t" + "|" + "\t \t\n" +
                    "\tD\t" + "|" + "\tE\t" + "|" + "\tF\t\n" +
                    "\t \t" + "|" + "\t \t" + "|" + "\t \t\n" +
                    "---------------------------\n" +
                    "\t \t" + "|" + "\t \t" + "|" + "\t \t\n" +
                    "\tG\t" + "|" + "\tH\t" + "|" + "\tI\t\n" +
                    "\t \t" + "|" + "\t \t" + "|" + "\t \t\n";
    static char[] spots = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I'};

    static boolean[] open = {true, true, true, true, true, true, true, true, true};
    static int row = 3;
    static int column = 3;
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("\t\t\tTic Tac Toe Game\nLet`s Start:\n");
        System.out.println(XOBoard);
        int winSign; // -1 >> no win, 0 >> user win, 1 >> compiler win.
        for (int i = 1; i <= 9; i++) {
            if (i % 2 != 0){
                userRound();
                winSign = win();
            }
            else {
                randomMove();
                winSign = win();
            }
            if (winSign == 0){
                System.out.println("Congratulations, you won!");
            }
            else if(winSign == 1){
                System.out.println("You lost. Better luck next time.");
            }
            else if(i == 9 && winSign == -1){
                System.out.println("It is a tie!");
            }
            System.out.print(XOBoard);
        }
    }
    static void userRound(){
        boolean validInput = false;
        do {
            System.out.print("Enter your play: ");
            String choiceChar = input.nextLine().toUpperCase(Locale.ROOT);

            switch (choiceChar) {
                case "A":
                    validInput = play(0, 'A');
                    changeXOBoard(0, choiceChar.charAt(0));
                    break;
                case "B":
                    validInput = play(0, 'B');
                    changeXOBoard(0, choiceChar.charAt(0));
                    break;
                case "C":
                    validInput = play(0, 'C');
                    changeXOBoard(0, choiceChar.charAt(0));
                    break;
                case "D":
                    validInput = play(0, 'D');
                    changeXOBoard(0, choiceChar.charAt(0));
                    break;
                case "E":
                    validInput = play(0, 'E');
                    changeXOBoard(0, choiceChar.charAt(0));
                    break;
                case "F":
                    validInput = play(0, 'F');
                    changeXOBoard(0, choiceChar.charAt(0));
                    break;
                case "G":
                    validInput = play(0, 'G');
                    changeXOBoard(0, choiceChar.charAt(0));
                    break;
                case "H":
                    validInput = play(0, 'H');
                    changeXOBoard(0, choiceChar.charAt(0));
                    break;
                case "I":
                    validInput = play(0, 'I');
                    changeXOBoard(0, choiceChar.charAt(0));
                    break;
                default:
                    System.out.println("There is no option for your input. Please try again.");
            }
            if (!validInput) {
                System.out.println("Spot already been used. Try another spot.");
            }
        }while (!validInput);
    }
    static boolean play(int playerDigit, char move){
        switch (move){
            case 'A':
                if (xoBoard[0][0] != 0 && xoBoard[0][0] != 1){
                    xoBoard[0][0] = playerDigit;
                    open[(int)move - 65] = false;
                    return true;
                }
                return false;
            case 'B':
                if (xoBoard[0][1] != 0 && xoBoard[0][1] != 1){
                    xoBoard[0][1] = playerDigit;
                    open[(int)move - 65] = false;
                    return true;
                }
                return false;
            case 'C':
                if (xoBoard[0][2] != 0 && xoBoard[0][2] != 1){
                    xoBoard[0][2] = playerDigit;
                    open[(int)move - 65] = false;
                    return true;
                }
                return false;
            case 'D':
                if (xoBoard[1][0] != 0 && xoBoard[1][0] != 1){
                    xoBoard[1][0] = playerDigit;
                    open[(int)move - 65] = false;
                    return true;
                }
                return false;
            case 'E':
                if (xoBoard[1][1] != 0 && xoBoard[1][1] != 1){
                    xoBoard[1][1] = playerDigit;
                    open[(int)move - 65] = false;
                    return true;
                }
                return false;
            case 'F':
                if (xoBoard[1][2] != 0 && xoBoard[1][2] != 1){
                    xoBoard[1][2] = playerDigit;
                    open[(int)move - 65] = false;
                    return true;
                }
                return false;
            case 'G':
                if (xoBoard[2][0] != 0 && xoBoard[2][0] != 1){
                    xoBoard[2][0] = playerDigit;
                    open[(int)move - 65] = false;
                    return true;
                }
                return false;
            case 'H':
                if (xoBoard[2][1] != 0 && xoBoard[2][1] != 1){
                    xoBoard[2][1] = playerDigit;
                    open[(int)move - 65] = false;
                    return true;
                }
                return false;
            case 'I':
                if (xoBoard[2][2] != 0 && xoBoard[2][2] != 1){
                    xoBoard[2][2] = playerDigit;
                    open[(int)move - 65] = false;
                    return true;
                }
                return false;
        }
        return false;
    }
    static void randomMove(){
        int move = 0;
        boolean validSpot = false;
        while (!validSpot) {
            move = (int) (Math.random() * 8 + 1); //generate random number between (1 to 9), for the available 9 spots in XO board
            if (open[move-1]){
                validSpot = play(1, (char) (move + 64)); //(char) 65 = 'A' character, (char) 66 = 'B' >> and move on,
            }                                                      // as the number ascending by one, also the char value for upper case characters
        }
        System.out.println("Computer round: ");
        changeXOBoard(1, (char)(move + 64));
        System.out.println(XOBoard);
    }
    static int win(){
        for (int i=0; i < row; i++){ //check if there is any horizontal win
            for (int j=0; j < column-1;){
                if (xoBoard[i][j] != xoBoard[i][++j]){
                    break;
                }
                return xoBoard[i][j];
            }
        }
        for (int i=0; i < column; i++){ //check if there is any vertical win
            for (int j=0; j < row-1;){
                if (xoBoard[j][i] != xoBoard[++j][i]){
                    break;
                }
                return xoBoard[i][j];
            }
        }
        if (xoBoard[0][0] == xoBoard[1][1] && xoBoard[1][1] == xoBoard[2][2]){
            return xoBoard[0][0];
        }
        if (xoBoard[0][2] == xoBoard[1][1] && xoBoard[1][1] == xoBoard[2][0]){
            return xoBoard[0][0];
        }
        return -1; // return 0 if user win, 1 for compiler, and -1 if there was not any win.
    }
    static void changeXOBoard(int playerDigit, char change){
        if (playerDigit == 0) {
            XOBoard = XOBoard.replace(change, 'O');
        }
        else if (playerDigit == 1){
            XOBoard = XOBoard.replace(change, 'X');
        }
    }
}