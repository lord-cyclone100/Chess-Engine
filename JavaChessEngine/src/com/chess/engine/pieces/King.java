package com.chess.engine.pieces;

import com.chess.engine.*;

import java.util.ArrayList;
import java.util.List;

public class King extends Piece {
    public King(PlayerColor color, Position pos) { super(color, pos); }

    @Override
    public char getSymbol() { return (color == PlayerColor.WHITE ? 'K' : 'k'); }

    @Override
    public List<Position> getLegalMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        int[][] directions = {
                {-1,-1}, {-1,0}, {-1,1},
                {0,-1},          {0,1},
                {1,-1}, {1,0}, {1,1}
        };

        for(int[] d : directions) {
            Position next = new Position(position.getRow() + d[0], position.getCol() + d[1]);
            if(next.isValid()) {
                Piece p = board.getPiece(next);
                if(p == null || p.getColor() != color) moves.add(next);
            }
        }

        // Castling can be added here in future (currently excluded for simplicity).

        return moves;
    }
}
