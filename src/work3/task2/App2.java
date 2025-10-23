package work3.task2;

/**
 * Main class;
 * @author Artem Melnyk
 */
public class App2 {

    /**
     * Called when program starts. Create instances of classes and then calls their methods;
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        FileItem file1 = new FileItem("src/main.cpp", ".cpp");
        FileItem file2 = new FileItem("src/other/lab2.java", ".java");
        FileItem file3 = new FileItem("src/lib.a", ".a");

        DirectoryItem dir1 = new DirectoryItem("src");
        DirectoryItem dir2 = new DirectoryItem("src/other");

        dir1.add(dir2);
        dir1.add(file1);
        dir1.add(file3);
        dir2.add(file2);

        System.out.println("Subsystem recursive walk-through");
        dir1.show();

    }
}
