package work3.task1;

/**
 * Interface for all Image types; Connect proxy and real image via method;
 * Consists of one abstract method;
 * @see work3.task1.Proxy
 * @see work3.task1.RealImage
 */
public interface Image {

    /**
     * Abstract method that returns color of specific pixel
     * @param x Parameter of type int that represent X coordinate
     * @param y Parameter of type int that represent Y coordinate
     */
    void getPixelColor(int x, int y);
}
