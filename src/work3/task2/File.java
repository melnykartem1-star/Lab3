package work3.task2;

/**
 * Interface that extends FileSystemItem interface. Represents files in subsystem. Consist of three abstract method
 * @see work3.task2.FileSystemItem
 */
public interface File extends FileSystemItem{

    /**
     * Abstract method that open the file, or creates if it don't exist
     * @param path The parameter that represents path of file
     * @param createIfNotExist The boolean parameter that represents absence of file and the flag for it creation
     */
    void open(String path, boolean createIfNotExist);

    /**
     * Abstract method that delete the file
     * @param path The parameter that represents path of file
     */
    void delete(String path);

    /**
     * Abstract method that close the file
     */
    void close();

}
