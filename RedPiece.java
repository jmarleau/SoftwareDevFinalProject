import java.awt.*;

public class RedPiece extends Piece {

    @Override
    public Color getColor() {
        return Color.RED;
    }

    @Override
    public int getForwardDirection() {
        return 1;
    }
}