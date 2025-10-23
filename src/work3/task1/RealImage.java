package work3.task1;

/**
 * Class that implements interface Image. Represent the real image with size
 * @see work3.task1.Image
 */
public class RealImage implements Image{

    /**
     * Private fields of type int that represent two pixels
     */
    private int x1, x2;
    /**
     * Private fields of type int that represent two pixels
     */
    private int y1, y2;

    /**
     * Constructor that creates new image instance
     * @param x1 Parameter of type int that represent X coordinate of first pixel
     * @param x2 Parameter of type int that represent X coordinate of second pixel
     * @param y1 Parameter of type int that represent Y coordinate of first pixel
     * @param y2 Parameter of type int that represent Y coordinate of second pixel
     */
    public RealImage(int x1, int x2, int y1, int y2) {
        this.x1 = x1;
        this.x2 = x2;
        this.y1 = y1;
        this.y2 = y2;
    }

    /**
     * Concrete method that returns color of specific pixel
     * @param x Parameter of type int that represent X coordinate
     * @param y Parameter of type int that represent Y coordinate
     */
    @Override
    public void getPixelColor(int x, int y) {
        System.out.printf("""
                Get colour of pixel (%d; %d)
                """, x, y);
    }

    public int getX1() {return x1;}
    public int getX2() {return x2;}
    public int getY1() {return y1;}
    public int getY2() {return y2;}
}
