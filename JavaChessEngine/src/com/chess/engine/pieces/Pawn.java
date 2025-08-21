package com.chess.engine.pieces;

import com.chess.engine.*;

import java.util.ArrayList;
import java.util.List;

public class Pawn extends Piece {

    public Pawn(PlayerColor color, Position position) {
        super(color, position);
    }

    @Override
    public char getSymbol() {
        return (color == PlayerColor.WHITE ? 'P' : 'p');
    }

    @Override
    public List<Position> getLegalMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        int direction = (color == PlayerColor.WHITE) ? -1 : 1;
        int startRow = (color == PlayerColor.WHITE) ? 6 : 1;

        // Forward 1
        Position oneStep = new Position(position.getRow() + direction, position.getCol());
        if(oneStep.isValid() && board.getPiece(oneStep) == null) {
            moves.add(oneStep);

            // Forward 2 from start
            Position twoStep = new Position(position.getRow() + 2*direction, position.getCol());
            if(position.getRow() == startRow && board.getPiece(twoStep) == null) {
                moves.add(twoStep);
            }
        }

        // Captures
        int[] cols = {-1, 1};
        for(int dc : cols) {
            Position diag = new Position(position.getRow() + direction, position.getCol() + dc);
            if(diag.isValid()) {
                Piece enemy = board.getPiece(diag);
                if(enemy != null && enemy.getColor() != color) {
                    moves.add(diag);
                }
            }
        }

        return moves;
    }
}
