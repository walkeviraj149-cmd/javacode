import java.time.LocalDateTime;

public class JenkinsTest {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("Jenkins Java viraj Build Verification: SUCCESS!");
        System.out.println("Java Version : " + System.getProperty("java.version"));
        System.out.println("OS Name      : " + System.getProperty("os.name"));
        System.out.println("Timestamp    : " + LocalDateTime.now());
        System.out.println("=========================================");
    }
}
