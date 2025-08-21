package com.chess.engine.pieces;

import com.chess.engine.*;

import java.util.ArrayList;
import java.util.List;

public class Bishop extends Piece {
    public Bishop(PlayerColor color, Position pos) { super(color, pos); }

    @Override
    public char getSymbol() { return (color == PlayerColor.WHITE ? 'B' : 'b'); }

    @Override
    public List<Position> getLegalMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        int[][] directions = {{1,1},{1,-1},{-1,1},{-1,-1}};

        for(int[] d : directions) {
            int row = position.getRow();
            int col = position.getCol();
            while(true) {
                row += d[0];
                col += d[1];
                Position next = new Position(row,col);
                if(!next.isValid()) break;
                Piece p = board.getPiece(next);
                if(p == null) {
                    moves.add(next);
                } else {
                    if(p.getColor() != color) moves.add(next);
                    break;
                }
            }
        }
        return moves;
    }
}
