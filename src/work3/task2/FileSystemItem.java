package work3.task2;

/**
 * The root interface of the subsystem of files. Consist of two abstract methods
 */
public interface FileSystemItem {

    /**
     * The abstract method that creates file subsystem item
     */
    void create();

    /**
     * The abstract method that deletes file subsystem item
     */
    void destroy();
}
