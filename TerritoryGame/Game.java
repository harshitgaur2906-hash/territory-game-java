import java.util.Scanner;

public class Game {

    private Board board;
    private Player player1, player2;
    private Player currentPlayer;
    private Scanner sc;

    public Game(int size) {
        board = new Board(size);
        player1 = new Player("Player 1", 'X');
        player2 = new Player("Player 2", 'O');
        currentPlayer = player1;
        sc = new Scanner(System.in);
    }

    public void start() {
        while (!board.isFull()) {
            board.display();

            System.out.println(currentPlayer.getName() + " turn");
            System.out.print("Enter row and column: ");

            int r = sc.nextInt();
            int c = sc.nextInt();

            if (board.makeMove(r, c, currentPlayer.getSymbol())) {
                CaptureLogic.capture(board);
                changeTurn();
            } else {
                System.out.println("Invalid move, try again");
            }
        }
        endGame();
    }

    private void changeTurn() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    private void endGame() {
        board.display();

        int x = board.count('X');
        int o = board.count('O');

        System.out.println("Final Score:");
        System.out.println("Player 1 (X): " + x);
        System.out.println("Player 2 (O): " + o);

        if (x > o)
            System.out.println("Player 1 Wins");
        else if (o > x)
            System.out.println("Player 2 Wins");
        else
            System.out.println("Draw");
    }
}