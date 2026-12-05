import java.util.Arrays;
import java.util.InputMismatchException;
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
    static String XOBoard;
    //spots array to detect the character corresponding to the random number generated for the compiler move, and then use it to change the game board
    static char[] spots = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I'};

    static boolean[] open = new boolean[9];
    static int row = 3;
    static int column = 3;
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("\t\t\tTic Tac Toe Game\nLet`s Start:\n");
        System.out.println("1. Winner of one round.\n2. Winner of three rounds.");
        int roundsNum = (getIntInput("Enter your choice: ") == 1) ? 1 : 3;
        int userWin = 0;
        int compilerWin = 0;
        for (int r = 1; r <= roundsNum; r++) {
            XOBoard = setXOBoard();
            Arrays.fill(open, true);
            setXOBoardArray();
            if (roundsNum != 1){
                System.out.println("\nRound Number '" + r + "': ");
            }
            System.out.println(XOBoard);
            int winSign; // -1 >> no win, 0 >> user win, 1 >> compiler win.
            for (int i = 1; i <= 9; i++) {
                if (i % 2 != 0) {
                    userRound();
                } else {
                    System.out.println("Computer round: ");
                    randomMove();
                    System.out.print(XOBoard);
                }
                if (i >= 5) {
                    winSign = win();
                    if (winSign == 0) {
                        userWin++;
                        System.out.print(XOBoard);
                        System.out.println("Congratulations, you won!");
                        break;
                    } else if (winSign == 1) {
                        compilerWin++;
                        System.out.println("You lost. Better luck next time.");
                        break;
                    } else if (i == 9 && winSign == -1) {
                        System.out.print(XOBoard);
                        System.out.println("It is a tie! Better luck next time.");
                    }
                }
            }
            if (userWin == 2 || compilerWin ==2){
                break;
            }
        }
        if (roundsNum == 3) {
            winnerDisplay(userWin, compilerWin);
        }
    }

    static void userRound() {
        boolean validInput = false;
        do {
            System.out.print("Enter your play: ");
            String choiceChar = input.nextLine().toUpperCase(Locale.ROOT);
            if (containOneLetter(choiceChar)) { // to prevent repeat the same stip if the user enter space char accidentally
                char ch = choiceChar.trim().charAt(0);
                if (play(0, ch)) {
                    validInput = true;
                }
                else if(charIndex(ch) == -1){
                    System.out.println("There is no option for your input. Please try again.");
                }
                else {
                    System.out.println("'" + ch + "'" + " spot already been used. Try another spot.");
                }
            } else {
                System.out.println("Invalid input. Please try again.");
            }
        } while (!validInput);
    }

    static boolean containOneLetter(String str) {
        int letterCount = 0;
        for (int i = 0; i < str.length(); i++) {
            if (Character.isLetter(str.charAt(i))) {
                letterCount++;
            } else if (!Character.isSpaceChar(str.charAt(i))) {
                return false;// if the character is not a letter nor space that means is contain special character or number, hence method return false
            }
        }
        return letterCount == 1;
    }

    static void randomMove() {// control random move of the compiler
        int move = 0;
        boolean validSpot = false;
        while (!validSpot) {
            move = randomIntNumInRange(); //return random number (1 - 9)
            validSpot = open[move - 1];
        }
        play(1, spots[move - 1]);
        changeXOBoard(1, spots[move - 1]);
        open[move - 1] = false;
    }

    static int randomIntNumInRange() {//generate random number between (1 to 9), for the available 9 spots in XO board
        return ((int) (Math.random() * ((9 - 1) + 1)) + 1);
    }

    static boolean play(int playerDigit, char move) {
        int index = charIndex(move);//method return -1 if the input char does not match any of the board character choices to play
        if (index == -1) {
            return false;
        }
        else if (open[index]) {
            xoBoard[index / 3][index % 3] = playerDigit;
            changeXOBoard(playerDigit, move);
            open[index] = false;
            return true;
        }
        else {
            return false;
        }

    }

    static int charIndex(char ch) {
        for (int i = 0; i < spots.length; i++) {
            if (spots[i] == ch) {
                return i;
            }
        }
        return -1;
    }

    static int win() { //return 0 if user win, 1 for compiler, and -1 if there was not any win.
        for (int i = 0; i < row; i++) {
            if (xoBoard[i][0] == xoBoard[i][1] && xoBoard[i][1] == xoBoard[i][2]) { //check if there is a horizontal match
                return xoBoard[i][0];
            }
            if (xoBoard[0][i] == xoBoard[1][i] && xoBoard[1][i] == xoBoard[2][i]) { //check if there is a vertical match
                return xoBoard[0][i];
            }
        }
        if (xoBoard[0][0] == xoBoard[1][1] && xoBoard[1][1] == xoBoard[2][2]) { // check if there is a diagonal match, from top left to bottom right.
            return xoBoard[0][0];
        }
        if (xoBoard[0][2] == xoBoard[1][1] && xoBoard[1][1] == xoBoard[2][0]) { // check if there is a diagonal match, from top right to bottom left.
            return xoBoard[0][2];
        }
        return -1; // return -1 if there was not any match
    }

    static void changeXOBoard(int playerDigit, char change) {
        if (playerDigit == 0) {
            XOBoard = XOBoard.replace(change, 'O');
        } else if (playerDigit == 1) {
            XOBoard = XOBoard.replace(change, 'X');
        }
    }

    static int getIntInput(String ms){
        int choice = 0;
        boolean validInput = false;
        while(!validInput){
            System.out.print(ms);
            try {
                choice = input.nextInt();
                input.nextLine();
                validInput = true;
            }catch (InputMismatchException e){
                input.nextLine();
                System.out.println("Invalid input. Please select '1' or '2'.");
            }
            if (choice != 1 && choice != 2 && validInput){
                System.out.println("Invalid input. Please select '1' or '2'.");
                validInput = false;
            }
        }
        return choice;
    }

    static void winnerDisplay(int userWin, int comWin){
        if (userWin > comWin){
            System.out.println("Congratulations, you won " + userWin + " to " + comWin);
        }
        else if (comWin > userWin){
            System.out.println("You lost. Better luck next time " + userWin + " to " + comWin);
        }
        else {
            System.out.println("It is a tie! Better luck next time " + userWin + " to " + comWin);
        }
    }

    static String setXOBoard(){
        return "\t \t" + "|" + "\t \t" + "|" + "\t \t\n" +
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
    }

    static void setXOBoardArray(){
        for (int i=0; i< row; i++){
            for (int j=0; j<column; j++){
                xoBoard[i][j] = -1;
            }
        }
    }
}