package work3.task1;

/**
 * Class that implements interface Image. Represents proxy class in structure programming pattern. Defines access rule for image
 * @see work3.task1.Image
 * @see work3.task1.RealImage
 * @see work3.task1.RegionAccessRule
 */
public class Proxy implements Image{

    /**
     * Field that represent real image type
     */
    public RealImage realImage;
    /**
     * Field that represent rule type
     */
    public RegionAccessRule rule;

    /**
     * Constructor that creates "agent" between user and image with specific access rule for image
     * @param image Parameter that represents real image via aggregation
     * @param rule Parameter that represents access region rule for image
     */
    public Proxy(RealImage image, RegionAccessRule rule) {
        this.realImage = image;
        this.rule = rule;
    }

    /**
     * Concrete method that returns color of specific pixel if region rule is followed
     * @param x Parameter of type int that represent X coordinate
     * @param y Parameter of type int that represent Y coordinate
     */
    @Override
    public void getPixelColor(int x, int y) {
        if(rule.hasAccess(x,y)){
            System.out.printf("""
                    Access to pixel (%d; %d) is allowed
                    """, x,y);
            realImage.getPixelColor(x,y);
            return;
        }
        System.out.printf("""
                Access to pixel (%d; %d) is denied
                """, x,y);
    }
}
