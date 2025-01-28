import java.awt.*;
public class Board {


    char[][] grid;
    public Board() {
        grid = new char[8][8];


    }

    public char getPiece(int row, int col) {
        return grid[row][col];
    }

    public void setPiece(int row, int col, char playerColor) {
        if (playerColor == 'b') {
            grid[row][col] = 'b';
        } else {
            grid[row][col] = 'w';
        }
    }

    public static void drawBoard(Board board) {
        StdDraw.setPenColor(Color.black);
        for (int x = 1; x < 8; x++) {
            StdDraw.line(x, 0, x, 8);
        }
        for (int y = 1; y < 8; y++) {
            StdDraw.line(0, y, 8, y);
        }
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (board.grid[row][col] == 'b') {
                    StdDraw.setPenColor(Color.black);
                    StdDraw.filledCircle(row + 0.5, col + 0.5, 0.45);
                } else if (board.grid[row][col] == 'w') {
                    StdDraw.setPenColor(Color.white);
                    StdDraw.filledCircle(row + 0.5, col + 0.5, 0.45);
                }

            }
        }
    }

    public static void drawBoard(char[][] grid, Vector selectedPiece) {
        StdDraw.enableDoubleBuffering();
        StdDraw.setPenColor(Color.black);
        for (int x = 1; x < 8; x++) {
            StdDraw.line(x, 0, x, 8);
        }
        for (int y = 1; y < 8; y++) {
            StdDraw.line(0, y, 8, y);
        }
        // Draw shaded square for selected piece
        if (selectedPiece.x != -1 && selectedPiece.y != -1) {
            StdDraw.setPenColor(new Color(255, 255, 0, 128)); // Yellow with 50% opacity
            StdDraw.filledSquare(selectedPiece.x + 0.5, selectedPiece.y + 0.5, 0.5);
        }
        // Draw the board squares
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (grid[row][col] == 'b') {
                    StdDraw.setPenColor(Color.black);
                    StdDraw.filledCircle(row + 0.5, col + 0.5, 0.45);
                } else if (grid[row][col] == 'w') {
                    StdDraw.setPenColor(Color.white);
                    StdDraw.filledCircle(row + 0.5, col + 0.5, 0.45);
                }
            }
        }

        StdDraw.show();

    }



}
