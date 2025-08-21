package com.chess.engine;

import com.chess.engine.pieces.*;

public class Board {
    private final Piece[][] board;

    public Board() {
        board = new Piece[8][8];
        setupPieces();
    }

    public Piece getPiece(Position pos) {
        return board[pos.getRow()][pos.getCol()];
    }

    public void movePiece(Position from, Position to) {
        Piece p = getPiece(from);
        if(p == null) return;
        board[to.getRow()][to.getCol()] = p;
        board[from.getRow()][from.getCol()] = null;
        p.setPosition(to);
    }

    public boolean isCheck(PlayerColor color) {
        Position kingPos = findKing(color);
        if(kingPos == null) return false;

        for(int r=0;r<8;r++) {
            for(int c=0;c<8;c++) {
                Piece p = board[r][c];
                if(p != null && p.getColor() != color) {
                    for(Position pos : p.getLegalMoves(this)) {
                        if(pos.equals(kingPos)) return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean isCheckmate(PlayerColor color) {
        if(!isCheck(color)) return false;

        // Try every move
        for(int r=0;r<8;r++) {
            for(int c=0;c<8;c++) {
                Piece p = board[r][c];
                if(p != null && p.getColor() == color) {
                    for(Position dest : p.getLegalMoves(this)) {
                        Board copy = this.cloneBoard();
                        copy.movePiece(p.getPosition(), dest);
                        if(!copy.isCheck(color)) return false;
                    }
                }
            }
        }
        return true;
    }

    private Position findKing(PlayerColor color) {
        for(int r=0;r<8;r++) {
            for(int c=0;c<8;c++) {
                Piece p = board[r][c];
                if(p instanceof King && p.getColor() == color) return p.getPosition();
            }
        }
        return null;
    }

    private void setupPieces() {
        // Pawns
        for(int c=0;c<8;c++) {
            board[6][c] = new Pawn(PlayerColor.WHITE, new Position(6,c));
            board[1][c] = new Pawn(PlayerColor.BLACK, new Position(1,c));
        }

        // Rooks
        board[7][0] = new Rook(PlayerColor.WHITE, new Position(7,0));
        board[7][7] = new Rook(PlayerColor.WHITE, new Position(7,7));
        board[0][0] = new Rook(PlayerColor.BLACK, new Position(0,0));
        board[0][7] = new Rook(PlayerColor.BLACK, new Position(0,7));

        // Knights
        board[7][1] = new Knight(PlayerColor.WHITE, new Position(7,1));
        board[7][6] = new Knight(PlayerColor.WHITE, new Position(7,6));
        board[0][1] = new Knight(PlayerColor.BLACK, new Position(0,1));
        board[0][6] = new Knight(PlayerColor.BLACK, new Position(0,6));

        // Bishops
        board[7][2] = new Bishop(PlayerColor.WHITE, new Position(7,2));
        board[7][5] = new Bishop(PlayerColor.WHITE, new Position(7,5));
        board[0][2] = new Bishop(PlayerColor.BLACK, new Position(0,2));
        board[0][5] = new Bishop(PlayerColor.BLACK, new Position(0,5));

        // Queens
        board[7][3] = new Queen(PlayerColor.WHITE, new Position(7,3));
        board[0][3] = new Queen(PlayerColor.BLACK, new Position(0,3));

        // Kings
        board[7][4] = new King(PlayerColor.WHITE, new Position(7,4));
        board[0][4] = new King(PlayerColor.BLACK, new Position(0,4));
    }

    public void printBoard() {
        for(int r=0;r<8;r++) {
            for(int c=0;c<8;c++) {
                Piece p = board[r][c];
                System.out.print((p==null ? "." : p.getSymbol()) + " ");
            }
            System.out.println();
        }
    }

    public Board cloneBoard() {
        Board copy = new Board(true);
        for(int r=0;r<8;r++) {
            for(int c=0;c<8;c++) {
                copy.board[r][c] = this.board[r][c];
                if(copy.board[r][c] != null) {
                    Position pos = new Position(r,c);
                    copy.board[r][c].setPosition(pos);
                }
            }
        }
        return copy;
    }

    // private constructor for cloning
    private Board(boolean empty) { board = new Piece[8][8]; }
}
