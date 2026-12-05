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

    //spots array to detect the character corresponding to the random number generated for the compiler move, and then use it to change the game board
    static char[] spots = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I'};
    static boolean[] open = {true, true, true, true, true, true, true, true, true};
    static char[] prog= {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};
    static int row = 3;
    static int column = 3;
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        //char[] prog = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I'}; // to work throw filling board progress
        String XOBoard = setXOBoard(spots);
        System.out.println("\t\t\tTic Tac Toe Game\nLet`s Start:\n");
        System.out.println(XOBoard);
        //System.out.println(Arrays.toString(prog));
        //setCharArray(prog);
        //System.out.println(Arrays.toString(prog));
        //System.out.println(XOBoard);
        int winSign; // -1 >> no win, 0 >> user win, 1 >> compiler win.
        for (int i = 1; i <= 9; i++) {
            if (i % 2 != 0){
                userRound();
            }
            else {
                System.out.println("Computer round: ");
                randomMove();
                XOBoard = setXOBoard(prog);
                System.out.print(XOBoard);
            }
            if (i >= 5) {
                winSign = win();
                if (winSign == 0) {
                    XOBoard = setXOBoard(prog);
                    System.out.print(XOBoard);
                    System.out.println("Congratulations, you won!");
                    break;
                } else if (winSign == 1) {
                    XOBoard = setXOBoard(prog);
                    System.out.print(XOBoard);
                    System.out.println("You lost. Better luck next time.");
                    break;
                } else if (i == 9 && winSign == -1) {
                    XOBoard = setXOBoard(prog);
                    System.out.print(XOBoard);
                    System.out.println("It is a tie!");
                }
            }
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
            move = randomIntNumInRange(); //return random number (1 - 9)
            validSpot = open [move -1];
        }
        play(1, spots[move - 1]);
        open[move - 1] = false;
    }// control random move of the compiler
    static int randomIntNumInRange(){//generate random number between (1 to 9), for the available 9 spots in XO board
        return ((int)(Math.random()* ((9 - 1) + 1)) + 1);
    }
    static boolean play(int playerDigit, char moveChar){
        int index = charIndex(moveChar);//method return -1 if the input char does not match any of the board character choices to play
        if (index == -1){return false;}
        if (open[index]){
            xoBoard[index/3][index%3] = playerDigit;
            prog[index] = (playerDigit == 0) ? 'O': 'X';
            open[index] = false;
            return true;
        }
        return false;

    }
    static int charIndex(char ch){
        for (int i=0; i < spots.length; i++){
            if (spots[i] == ch){
                return i;
            }
        }
        return -1;
    }
    static int win(){ //return 0 if user win, 1 for compiler, and -1 if there was not any win.
        for (int i=0; i < row; i++) {
            if (xoBoard[i][0] == xoBoard[i][1] && xoBoard[i][1] == xoBoard[i][2]) { //check if there is a horizontal match
                return xoBoard[i][0];
            }
            if (xoBoard[0][i] == xoBoard[1][i] && xoBoard[1][i] == xoBoard[2][i]) { //check if there is a vertical match
                return xoBoard[0][i];
            }
        }
        if (xoBoard[0][0] == xoBoard[1][1] && xoBoard[1][1] == xoBoard[2][2]){ // check if there is a diagonal match, from top left to bottom right.
            return xoBoard[0][0];
        }
        if (xoBoard[0][2] == xoBoard[1][1] && xoBoard[1][1] == xoBoard[2][0]){ // check if there is a diagonal match, from top right to bottom left.
            return xoBoard[0][0];
        }
        return -1; // return -1 if there was not any match
    }
    //static void setCharArray(char[] prog){
        /*for (int i=0; i < prog.length; i++){
            prog[i] = ' ';
        }
    }*/
    static String setXOBoard(char[] prog){
        return String.format(
                "\t \t" + "|" + "\t \t" + "|" + "\t \t\n" +
                        "\t%c\t" + "|" + "\t%c\t" + "|" + "\t%c\t\n" +
                        "\t \t" + "|" + "\t \t" + "|" + "\t \t\n" +
                        "---------------------------\n" +
                        "\t \t" + "|" + "\t \t" + "|" + "\t \t\n" +
                        "\t%c\t" + "|" + "\t%c\t" + "|" + "\t%c\t\n" +
                        "\t \t" + "|" + "\t \t" + "|" + "\t \t\n" +
                        "---------------------------\n" +
                        "\t \t" + "|" + "\t \t" + "|" + "\t \t\n" +
                        "\t%c\t" + "|" + "\t%c\t" + "|" + "\t%c\t\n" +
                        "\t \t" + "|" + "\t \t" + "|" + "\t \t\n",
                prog[0], prog[1], prog[2], prog[3], prog[4], prog[5], prog[6], prog[7], prog[8]);
    }
}