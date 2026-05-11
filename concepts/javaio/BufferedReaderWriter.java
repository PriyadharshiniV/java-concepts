package concepts.javaio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

/**
 * Reading and Writing Text files
 */
public class BufferedReaderWriter {
    public static void main(String[] args) {
        Path path = Path.of("./files/file.txt");

        try (BufferedReader reader = Files.newBufferedReader(path); 
             Stream<String> lines = reader.lines();) {
                long count = lines.count();
                IO.println("count = " + count);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        Charset charset = Charset.forName("US-ASCII");
        String s = "This is the new content we are going to write to the file";
        try (BufferedWriter writer = Files.newBufferedWriter(path, charset)) {
            writer.write(s, 0, s.length());
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
