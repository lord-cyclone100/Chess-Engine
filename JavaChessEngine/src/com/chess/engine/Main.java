package com.chess.engine;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        Scanner sc = new Scanner(System.in);
        PlayerColor turn = PlayerColor.WHITE;

        while (true) {
            board.printBoard();
            System.out.println(turn + " to move");
            if(board.isCheckmate(turn)) {
                System.out.println("CHECKMATE! " + (turn==PlayerColor.WHITE?"BLACK":"WHITE") + " wins.");
                break;
            }

            System.out.print("Enter move (fromRow fromCol toRow toCol): ");
            int fr = sc.nextInt();
            int fc = sc.nextInt();
            int tr = sc.nextInt();
            int tc = sc.nextInt();
            Position from = new Position(fr,fc);
            Position to = new Position(tr,tc);

            if(board.getPiece(from)==null || board.getPiece(from).getColor()!=turn) {
                System.out.println("Invalid piece. Try again.");
                continue;
            }

            if(!board.getPiece(from).getLegalMoves(board).contains(to)) {
                System.out.println("Illegal move!");
                continue;
            }

            board.movePiece(from,to);

            if(board.isCheck(turn)) {
                System.out.println("You cannot move into check!");
                // undo not implemented, just break
            } else {
                turn = (turn==PlayerColor.WHITE? PlayerColor.BLACK: PlayerColor.WHITE);
            }
        }
    }
}
