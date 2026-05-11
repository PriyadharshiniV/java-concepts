package concepts.streams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class FileReadStream {
    /** Any I/O resource, should be closed when you do not need it anymore.
     * Since we will use file resource using the Stream API, how are we going to handle it?
     * 
     * The Stream interface extends the BaseStream interface which extends which extends the 
     * AutoCloseable interface. A stream is itself a resource that you can close in case you need.
     * This was not really needed in all the in-memory but when dealing with I/O resources, it becomes mandatory.
     * 
     * The try-with-resources pattern will call the close() method of your stream, which will in turn
     * properly close the text file you have passed.
     */
    public static void main(String[] args) {
        // Pointing to the vs code log file
        Path log = Path.of("/Users/Priyadharshini/Library/Application Support/Code/logs/20260509T104934/main.log");
        try (Stream<String> lines = Files.lines(log)) {
            long warnings = lines.filter(line -> line.contains("warning")).count();
            IO.println("Number of warnings = " + warnings);
        } catch (IOException e) {
            IO.println("Exception occurred: " + e.getLocalizedMessage());
        }

    }
}
