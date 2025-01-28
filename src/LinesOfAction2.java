import javax.swing.text.Position;
import java.awt.*;
public class LinesOfAction2 {

    public static void main(String[] args) throws InterruptedException {
        Board board = new Board();
        initGame(board);
        Board.drawBoard(board);
        Vector selectedPiece = new Vector();
        Vector selectedDest = new Vector();
        char currentPlayer = 'b';
        int i = 0;
        while(gameOver(board) == false) {
            i = 0;
            //SELECTS PIECE AND SHOWS OPTIONS
            while (i == 0) {
                if (StdDraw.isMousePressed()) {
                    selectedPiece = handleMouseSelect();
                    if (board.grid[selectedPiece.x][selectedPiece.y] == currentPlayer) {
                        displayOptions(board,selectedPiece,true);
                        board.drawBoard(board.grid, selectedPiece);
                        i++;
                    } else {
                        selectedPiece = new Vector();
                    }
                }
            }
            Thread.sleep(1000);
            i = 0;
            //SELECTS DESTINATION AND MOVES THERE
            while (i == 0) {
                if (StdDraw.isMousePressed()) {
                    selectedDest = handleMouseSelect();
                    if (legal(board, selectedPiece, selectedDest)) {
                        move(board, selectedPiece, selectedDest);
                        displayOptions(board,selectedPiece,false);
                        board.drawBoard(board.grid, selectedPiece);
                        StdDraw.setPenColor(new Color(196, 164, 132));
                        StdDraw.filledSquare(selectedPiece.x+0.5, selectedPiece.y+0.5, 0.5);
                        char newPlayer = switchPlayer(currentPlayer);
                        currentPlayer = newPlayer;
                        i++;
                    }
                }
            }
        }

    }


    public static Board initGame(Board board) {
        StdDraw.setXscale(0, 8);
        StdDraw.setYscale(0, 8);
        StdDraw.setPenColor(new Color(196, 164, 132));
        StdDraw.filledSquare(0, 0, 8);
        //put pieces in initial places
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if ((row == 0 || row == 7) && (col > 0 && col < 7)) {
                    board.grid[row][col] = 'w';
                } else if ((col == 0 || col == 7) && (row > 0 && row < 7)) {
                    board.grid[row][col] = 'b';
                } else {
                    board.grid[row][col] = '.';
                }
            }
        }

        return board;
    }
// (current x position, current y position, intended direction, how many spots away)
    public static void move (Board board, Vector position, Vector destination) {
        Vector direction = new Vector();
        direction = direction(position,destination);
        StdDraw.setPenColor(new Color(196, 164, 132));
        StdDraw.filledSquare(position.x+0.5, position.y+0.5, 0.5);
        char currentPlayer = board.grid[position.x][position.y];
        board.grid[direction.x + position.x][direction.y + position.y] = currentPlayer;
        board.grid[position.x][position.y]= '.';


    }

    public static void displayOptions(Board board, Vector position, boolean show){
        Vector possible = new Vector();
        StdDraw.enableDoubleBuffering();
        // display
        if(show == true) {
            for (int x = 0; x < 8; x++) {
                possible.x = x;
                for (int y = 0; y < 8; y++) {
                    possible.y = y;
                    if (legal(board, position, possible) == true) {
                        StdDraw.setPenColor(new Color(255, 255, 0, 128)); // Yellow with 50% opacity
                        StdDraw.filledSquare(possible.x + 0.5, possible.y + 0.5, 0.5);
                    }
                }
            }
            //turn off display
        }else {
            StdDraw.setPenColor(new Color(196, 164, 132));
            StdDraw.filledSquare(0, 0, 8);
        }
    }

    public static boolean legal(Board board, Vector position, Vector destination) {
        Vector direction = direction(position, destination);
        char currentPlayer = board.grid[position.x][position.y];
        int distance = 0;
        //MAKES SURE IT'S A LEGAL direction
        if(board.grid[destination.x][destination.y] == currentPlayer){
            return false;
        }
        if(direction.x == 0 && direction.y ==0){
            return false;
        }
        if (direction.y * direction.x == 0 || Math.abs(direction.x/direction.y)==1){
            if(direction.x * direction.y ==0 ) {
                distance = (int) Math.sqrt(Math.pow(direction.x, 2) + Math.pow(direction.y, 2));
            }else{
                distance = Math.abs(direction.x);
            }
            //checks if legal distance
            if(shared(board,position, destination) == distance){
                return true;
            }
        }

        return false;

    }


    public static Vector direction(Vector selectedPiece, Vector destination){
        Vector direction = new Vector();
        direction.x = destination.x - selectedPiece.x;
        direction.y =  destination.y - selectedPiece.y;
        return direction;

    }
    // handles user clicking on board. allows user to select a piece of their player color. drawBoard method highlights the selected piece, as well as shows possible moves.
    public static Vector handleMouseSelect(){
        Vector clicked = new Vector();
        clicked.y = (int) StdDraw.mouseY();
        clicked.x = (int) StdDraw.mouseX();
        return(clicked);

    }

    //returns number of pieces on the line of action
    public static int shared(Board board, Vector position, Vector destination) {
        char currentPlayer = board.grid[position.x][position.y];
        Vector direction = direction(position, destination);
        int shared = 0;
        //horizontal
        if (direction.y == 0) {
            for (int x = 0; x < 8; x++) {
                if (board.grid[x][position.y] != '.') {
                    shared++;
                }
                //no skipping over the opponent's piece
                if (x > 1 && board.grid[x - 1][position.y] == switchPlayer(currentPlayer)) {
                    return 0;
                }
            }
            return shared;
        }
        // vertical
        int xIntercept = destination.x - destination.y;
        int yIntercept = destination.y - destination.x;
        int negIntercept = destination.x + destination.y;
        if (direction.x == 0) {
            for (int y = 0; y < 8; y++) {
                if (board.grid[position.x][y] != '.') {
                    shared++;
                }
                //no skipping over the opponent's piece
                if (y > 1 && board.grid[position.x][y - 1] == switchPlayer(currentPlayer)) {
                    return 0;
                }
            }
            return shared;
            // y = x. aka diagnol... gets complicated because outside the 0-8 range I get an error. I needed lots of math
        } else if (direction.y == direction.x) {
            if (xIntercept >= 0) {
                for (int y = 0; y < 8 - xIntercept; y++) {
                    if (board.grid[y + xIntercept][y] != '.') {
                        shared++;
                    }
                    //no skipping over the opponent's piece
                    if (y > 1 && board.grid[y + xIntercept - 1][y - 1] == switchPlayer(currentPlayer)) {
                        return 0;
                    }

                }
                return shared;
            } else {
                for (int x = 0; x < 8 - yIntercept; x++) {
                    if (board.grid[x][x + yIntercept] != '.') {
                        shared++;
                    }
                    //no skipping over the opponent's piece
                    if (x > 1 && board.grid[x - 1][x + yIntercept - 1] == switchPlayer(currentPlayer)) {
                        return 0;
                    }

                }
                return shared;
            }
        } else if (direction.y == -direction.x) {
            if (negIntercept < 8) {
                for (int y = negIntercept; y >= 0; y--) {
                    if (board.grid[negIntercept - y][y] != '.') {
                        shared++;
                    }
                }
                return shared;
            } else {
               for (int x = negIntercept - 7; x < 8; x++) {
                    if (board.grid[x][negIntercept - x] != '.') {
                        shared++;
                    }
                }
                return shared;
            }
        }
        return 0;
    }


    public static char switchPlayer(char currentPlayer) {
        if (currentPlayer == 'b') {
            return 'w';
        } else {
            return 'b';
        }
    }


    //closes game
    public static boolean gameOver(Board board) {
        int whiteCount = 0;
        int blackCount = 0;
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                if(board.grid[x][y]=='w') {
                    whiteCount++;
                }else if(board.grid[x][y]=='b'){
                    blackCount++;
                }
            }
        }
        if(whiteCount==1){
            StdOut.println("Black wins");
            return true;
        }else if (blackCount == 1){
            StdOut.println("White wins");
            return true;
        }
        return false;
    }

    }
