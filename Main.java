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
    //spots array to detect the character corresponding to the random number generated for the compiler move, and then use it to change the game board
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
            }
            else {
                System.out.println("Computer round: ");
                randomMove();
            }
            System.out.print(XOBoard);
            if (i >= 5) {
                winSign = win();
                if (winSign == 0) {
                    System.out.println("Congratulations, you won!");
                    break;
                } else if (winSign == 1) {
                    System.out.println("You lost. Better luck next time.");
                    break;
                } else if (i == 9 && winSign == -1) {
                    System.out.println("It is a tie!");
                }
            }
        }
    }
    static void userRound(){
        boolean validInput = false;
        do {
            System.out.print("Enter your play: ");
            String choiceChar = input.nextLine().toUpperCase(Locale.ROOT);
            if (containOneLetter(choiceChar)){ // to prevent repeat the same stip if the user enter space char accidentally
                if (play(0, choiceChar.trim().charAt(0))){
                    validInput = true;
                }
                else{
                    System.out.println("There is no option for your input. Please try again.");
                }
            }
            else{
                System.out.println("Invalid input. Please try again.");
            }
        }while (!validInput);
    }
    static boolean containOneLetter(String str){
        int letterCount = 0;
        for (int i=0; i < str.length(); i++){
            if (Character.isLetter(str.charAt(i))){
                letterCount++;
            }
            else if (Character.isSpaceChar(str.charAt(i))){
                continue;
            }
            else{
                return false; // if the character is not a letter nor space that means is contain special character or number, hence method return false
            }
        }
        return letterCount == 1;
    }
    static void randomMove(){
        int move = 0;
        boolean validSpot = false;
        while (!validSpot) {
            move = randomIntNumInRange(9, 1); //generate random number between (1 to 9), for the available 9 spots in XO board
            validSpot = open [move -1];
        }
        play(1, spots[move - 1]);
        changeXOBoard(1, spots[move - 1]);
        open[move - 1] = false;
    }// control random move of the compiler
    static int randomIntNumInRange(int minRng, int maxRng){
        return ((int)(Math.random()* ((maxRng - minRng) + 1)) + minRng);
    }
    static boolean play(int playerDigit, char move){
        switch (move){
            case 'A':
                if (open[0]){
                    xoBoard[0][0] = playerDigit;
                    changeXOBoard(playerDigit, move);
                    open[0] = false;
                }
                else {System.out.println("\"" + move + "\"" + " spot already been used. Try another spot.");}
                break;
            case 'B':
                if (open[1]){
                    xoBoard[0][1] = playerDigit;
                    changeXOBoard(playerDigit, move);
                    open[1] = false;
                }
                else {System.out.println("\"" + move + "\"" + " spot already been used. Try another spot.");}
                break;
            case 'C':
                if (open[2]){
                    xoBoard[0][2] = playerDigit;
                    changeXOBoard(playerDigit, move);
                    open[2] = false;
                }
                else {System.out.println("\"" + move + "\"" + " spot already been used. Try another spot.");}
                break;
            case 'D':
                if (open[3]){
                    xoBoard[1][0] = playerDigit;
                    changeXOBoard(playerDigit, move);
                    open[3] = false;
                }
                else {System.out.println("\"" + move + "\"" + " spot already been used. Try another spot.");}
                break;
            case 'E':
                if (open[4]){
                    xoBoard[1][1] = playerDigit;
                    changeXOBoard(playerDigit, move);
                    open[4] = false;
                }
                else {System.out.println("\"" + move + "\"" + " spot already been used. Try another spot.");}
                break;
            case 'F':
                if (open[5]){
                    xoBoard[1][2] = playerDigit;
                    changeXOBoard(playerDigit, move);
                    open[5] = false;
                }
                else {System.out.println("\"" + move + "\"" + " spot already been used. Try another spot.");}
                break;
            case 'G':
                if (open[6]){
                    xoBoard[2][0] = playerDigit;
                    changeXOBoard(playerDigit, move);
                    open[6] = false;
                }
                else {System.out.println("\"" + move + "\"" + " spot already been used. Try another spot.");}
                break;
            case 'H':
                if (open[7]){
                    xoBoard[2][1] = playerDigit;
                    changeXOBoard(playerDigit, move);
                    open[7] = false;
                }
                else {System.out.println("\"" + move + "\"" + " spot already been used. Try another spot.");}
                break;
            case 'I':
                if (open[8]){
                    xoBoard[2][2] = playerDigit;
                    changeXOBoard(playerDigit, move);
                    open[8] = false;
                }
                else {System.out.println("\"" + move + "\"" + " spot already been used. Try another spot.");}
                break;
            default:
                return false;  //the input to play method does not match any of the choices to play >> that is why returning false to identify that and skip remaining command of the method
        }
        return true;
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
        if (xoBoard[0][0] == xoBoard[1][1] && xoBoard[1][1] == xoBoard[2][2]){ // check if there is a diagonal win, from top left to bottom right.
            return xoBoard[0][0];
        }
        if (xoBoard[0][2] == xoBoard[1][1] && xoBoard[1][1] == xoBoard[2][0]){ // check if there is a diagonal win, from top right to bottom left.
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