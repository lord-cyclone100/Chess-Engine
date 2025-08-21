package com.chess.engine.pieces;

import com.chess.engine.*;

import java.util.ArrayList;
import java.util.List;

public class Knight extends Piece {
    public Knight(PlayerColor color, Position pos) { super(color, pos); }

    @Override
    public char getSymbol() { return (color == PlayerColor.WHITE ? 'N' : 'n'); }

    @Override
    public List<Position> getLegalMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        int[][] offsets = {
                {-2, -1}, {-2, 1}, {-1, -2}, {-1, 2},
                {1, -2}, {1, 2}, {2, -1}, {2, 1}
        };
        for (int[] d : offsets) {
            Position next = new Position(position.getRow() + d[0], position.getCol() + d[1]);
            if (next.isValid()) {
                Piece target = board.getPiece(next);
                if (target == null || target.getColor() != color) moves.add(next);
            }
        }
        return moves;
    }
}
