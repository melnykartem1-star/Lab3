package work3.task1;

/**
 * Class that implements interface AccessRule. Defines the rule of access to specific pixel in image type within specific region
 * @see work3.task1.RealImage
 * @see work3.task1.AccessRules
 */
public class RegionAccessRule implements AccessRules{

    /**
     * Private fields of type int that represent two pixels
     */
    private int x1, x2;
    /**
     * Private fields of type int that represent two pixels
     */
    private int y1, y2;

    /**
     * Constructor that creates new region rule that is not out of bounds of image instance
     * @param x1 Parameter of type int that represent X coordinate of first pixel
     * @param x2 Parameter of type int that represent X coordinate of second pixel
     * @param y1 Parameter of type int that represent Y coordinate of first pixel
     * @param y2 Parameter of type int that represent Y coordinate of second pixel
     * @param image Parameter of type RealImage that represents bound for region rule
     */
    public RegionAccessRule(int x1, int x2, int y1, int y2, RealImage image) {
        this.x1 = Math.max(x1, image.getX1());
        this.x2 = Math.min(x2, image.getX2());
        this.y1 = Math.max(y1, image.getY1());
        this.y2 = Math.min(y2, image.getY2());
    }

    /**
     * Concrete method that defines access in specific region
     * @param x Parameter of type int that represent X coordinate
     * @param y Parameter of type int that represent Y coordinate
     * @return Return boolean value that represents allowed/denied
     */
    @Override
    public boolean hasAccess(int x, int y) {
        return (x1 < x && x < x2) && (y1 < y && y < y2);
    }
}
