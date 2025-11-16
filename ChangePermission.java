import java.io.File;

public class ChangePermission {
    public static void main(String[] args) {
        System.out.println("Akshit sharma 24csu363");

        File f = new File("test.txt");  // your file name

        if (f.exists()) {
            f.setReadable(true);
            f.setWritable(true);
            f.setExecutable(true);

            System.out.println("Permissions changed successfully.");
        } else {
            System.out.println("File not found.");
        }
    }
}