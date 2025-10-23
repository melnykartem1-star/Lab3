package work3.task2;

/**
 * Class that implements File interface. Represent real file
 * @see work3.task2.File
 */
public class FileItem implements File{

    /**
     * The field that represents path of file
     */
    public String path;

    /**
     * The field that represents extennsion of file
     */
    public String extension;

    /**
     * Constructor that creates new instance of file
     */
    public FileItem(String path, String extension) {
        this.path = path;
        this.extension = extension;
    }

    public String getPath() {return path;}

    /**
     * Concrete method that opens the file, or creates if it don't exist
     * @param path The parameter that represents path of file
     * @param createIfNotExist The boolean parameter that represents absence of file and the flag for it creation
     */
    @Override
    public void open(String path, boolean createIfNotExist) {
        if(createIfNotExist){
            create();
            System.out.printf("File %s opened", path);
        } else{
            System.out.printf("File %s opened", path);
        }
    }

    /**
     * Concrete method that delete file
     * @param path The parameter that represents path of file
     */
    @Override
    public void delete(String path) {
        System.out.printf("File %s deleted", path);
    }

    /**
     * Concrete method that close file
     */
    @Override
    public void close() {
        System.out.println("File closed");
    }

    /**
     * Concrete method that create file
     */
    @Override
    public void create() {
        System.out.printf("File %s created successfully", path);
    }

    /**
     * Concrete method that also delete file
     */
    @Override
    public void destroy() {
        delete(path);
    }
}
