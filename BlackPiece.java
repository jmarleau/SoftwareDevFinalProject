import java.awt.*;

public class BlackPiece extends Piece {

    @Override
    public Color getColor() {
        return Color.BLACK;
    }

    @Override
    public int getForwardDirection() {
        return -1;
    }
}
