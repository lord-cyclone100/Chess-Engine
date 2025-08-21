package com.chess.engine.pieces;

import com.chess.engine.*;

import java.util.List;

public abstract class Piece {
    protected final PlayerColor color;
    protected Position position;

    public Piece(PlayerColor color, Position position) {
        this.color = color;
        this.position = position;
    }

    public PlayerColor getColor() { return color; }
    public Position getPosition() { return position; }
    public void setPosition(Position pos) { this.position = pos; }

    public abstract char getSymbol();
    public abstract List<Position> getLegalMoves(Board board);
}
