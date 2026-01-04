import java.security.Security;

public class Tic_tac_toe {
    //public class TicTacToe {

  public static void main(String[] args) {

    char[] board = { '1', '2', '3',
                     '4', '5', '6',
                     '7', '8', '9' };

    var SquaresPlayed = 0;
    var whoseTurn = 'x';
    var gameEndingMessage = "";

    while (SquaresPlayed < 9) {
      printTheBoard(board);
      getTheUserToSelectTheirSquare(board, whoseTurn);
  
      if (theyWonTheGame(board, whoseTurn)) {
        gameEndingMessage = "You won!!! Congratulations!";
        break;
      } else if (SquaresPlayed == 9) {
        gameEndingMessage = "A tough battle fought to a draw!";
      } else {
        SquaresPlayed++;
        whoseTurn= (whoseTurn == 'x') ? 'o' : 'x';
        continue;
      }
    }
    printTheBoard(board);
    System.out.println(gameEndingMessage);
  }

  private static void printTheBoard(char[] board) {
    System.out.printf("%n %s | %s | %s %n", board[0], board[1], board[2]);
    System.out.println(" - + - + - ");
    System.out.printf(" %s | %s | %s %n",   board[3], board[4], board[5]);
    System.out.println(" - + - + - ");
    System.out.printf(" %s | %s | %s %n%n", board[6], board[7], board[8]);
  }

  private static void getTheUserToSelectTheirSquare(char[] board, char whoseTurn) {

    do {
      try {
        System.out.printf("Would player %s please choose an unchosen square:", whoseTurn);
        var scanner = new java.util.Scanner(System.in);
        var input = scanner.nextInt();

        if (Character.isDigit(board[input - 1])) {
          board[input - 1] = whoseTurn;
          break;
        } else {
          System.out.println("Sorry, that's taken.");
        }
      } catch (Exception e) {
        System.out.println("Something went wrong. Let's try that again.");
      }
      printTheBoard(board);
    } while (true);
  }

  private static boolean theyWonTheGame(char[] board, char whoseTurn) {
    return (board[0] + board[1] + board[2] == (whoseTurn * 3)) 
    || (board[3] + board[4] + board[5] == (whoseTurn * 3))    
    || (board[6] + board[7] + board[8] == (whoseTurn * 3))    
    || (board[0] + board[3] + board[6] == (whoseTurn * 3))     
    || (board[1] + board[4] + board[7] == (whoseTurn * 3))      
    || (board[2] + board[5] + board[8] == (whoseTurn * 3))      
    || (board[0] + board[4] + board[8] == (whoseTurn * 3))    
    || (board[2] + board[4] + board[6] == (whoseTurn * 3));   
  }
} 




