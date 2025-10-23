package work3.task2;

/**
 * Interface that extends FileSystemItem interface. Represents directories in subsystem. Consist of one abstract method
 * @see work3.task2.FileSystemItem
 */
public interface Directory extends FileSystemItem{

    /**
     * Concrete method that removes directory
     * @param path The parameter that represents path of directory
     */
    void rmdir(String path);

}
