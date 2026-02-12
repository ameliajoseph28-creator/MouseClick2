import java.awt.*;
public class Guppy {
    String name;
    Image aliveimage;
    Image deadimage;
    int xpos;
    int ypos;
    double dx;
    double dy;
    int width;
    Rectangle hitbox;
    boolean isAlive;
    int height;

public Guppy(int xposInput, int yposInput, double dxInput, double dyInput, int widthInput, int heightInput) {
    xpos = xposInput;
    ypos = yposInput;
    dx = dxInput;
    dy = dyInput;
    width = widthInput;
    height = heightInput;

    hitbox = new Rectangle(xpos,ypos,width,height);
}

    public static void main(String[] args) {

    }
}
