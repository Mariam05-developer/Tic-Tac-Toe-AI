package tictactoe;

/** A player's symbol. X always moves first. */
public enum Mark {
    X, O;

    public Mark opponent() {
        return this == X ? O : X;
    }
}
