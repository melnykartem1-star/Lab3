package work3.task1;

/**
 * Main class;
 * @author Artem Melnyk
 */
public class App1 {

    /**
     * Called when program starts. Create instances of classes and then calls their methods;
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        RealImage realImage1 = new RealImage(2,4,2,10);
        RegionAccessRule rule1 = new RegionAccessRule(2,4,2,10, realImage1);
        Image image1 = new Proxy(realImage1, rule1);
        System.out.println("Access inside bounds");
        image1.getPixelColor(3,3);

        RealImage realImage2 = new RealImage(0,3,-1,2);
        RegionAccessRule rule2 = new RegionAccessRule(-1,4,-2,3, realImage2);
        Image image2 = new Proxy(realImage2, rule2);
        System.out.println("\n Access outside bounds");
        image2.getPixelColor(5,1);

        RealImage realImage3 = new RealImage(0,5,0,5);
        RegionAccessRule rule3 = new RegionAccessRule(1,3,1,3, realImage3);
        Image image3 = new Proxy(realImage3, rule3);
        System.out.println("\n Multiple access tries");
        image3.getPixelColor(1,1);
        image3. getPixelColor(2,2);
        image3.getPixelColor(4,4);
    }
}