import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class InstanceReader {

    public static String read(String filename) throws Exception {
        InputStream is = InstanceReader.class.getClassLoader()
                .getResourceAsStream(filename);

        if (is == null)
            throw new RuntimeException("Resource not found: " + filename);

        return new String(is.readAllBytes(), StandardCharsets.UTF_8);
    }
}
