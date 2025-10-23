package work3.task1;

/**
 * Interface that represents all access rules.
 * Consist of one abstract method
 * @see work3.task1.RealImage
 * @see work3.task1.RegionAccessRule
 */
public interface AccessRules {

    /**
     * Abstract method that defines access via specific rules
     * @param x Parameter of type int that represent X coordinate
     * @param y Parameter of type int that represent Y coordinate
     * @return Return boolean value that represents allowed/denied
     */
    boolean hasAccess(int x, int y);
}
