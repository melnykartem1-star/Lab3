package work3.task2;

import java.util.ArrayList;
import java.util.List;

/**
 * Class that implements Directory interface. Represent real directory
 * @see work3.task2.Directory
 */
public class DirectoryItem implements Directory {

    /**
     * The field that represents path of directory
     */
    private String path;

    /**
     * The field that represents content of directory
     */
    private List<FileSystemItem> items = new ArrayList<>();

    /**
     * Constructor that creates new instance of directory
     */
    public DirectoryItem(String path) {
        this.path = path;
    }

    public String getPath() {return path;}

    /**
     * Method that add file or directory into current directory
     * @param item Parameter that represents file or directory
     */
    public void add(FileSystemItem item) {
        items.add(item);
    }

    /**
     * Method that remove file or directory from current directory
     * @param item Parameter that represents file or directory
     */
    public void remove(FileSystemItem item) {
        items.remove(item);
    }

    /**
     * Method that show content of current directory
     */
    public void show() {
        System.out.println("Directory: " + path);
        for (FileSystemItem item : items) {
            if (item instanceof FileItem f) {
                System.out.println("File: " + f.getPath());
            } else if (item instanceof DirectoryItem d) {
                d.show();
            }
        }
    }

    /**
     * Concrete method that create directory
     */
    @Override
    public void create() {
        System.out.println("Directory created: " + this.path);
        for (FileSystemItem item : items) {
            item.create();
        }
    }

    /**
     * Concrete method that remove directory
     */
    @Override
    public void destroy() {
        rmdir(path);
    }

    /**
     * Concrete method that also removes directory
     */
    @Override
    public void rmdir(String path) {
        for (FileSystemItem item : items) {
            if (item instanceof DirectoryItem d) {
                d.rmdir(d.getPath());
            } else if (item instanceof FileItem f) {
                f.delete(f.getPath());
            }
        }
        System.out.println("Directory removed: " + this.path);
    }
}
