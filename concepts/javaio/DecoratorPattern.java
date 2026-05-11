package concepts.javaio;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DecoratorPattern {
    public static void main(String[] args) {
        String message = """
        From fairest creatures we desire increase,
        That thereby beauty's rose might never die,
        But as the riper should by time decease
        His tender heir might bear his memory:
        But thou, contracted to thine own bright eyes,
        Feed'st thy light's flame with self-substantial fuel,
        Making a famine where abundance lies,
        Thyself thy foe, to thy sweet self too cruel.
        Thou that art now the world's fresh ornament,
        And only herald to the gaudy spring,
        Within thine own bud buriest thy content,
        And, tender churl, mak'st waste in niggardly.
        Pity the world, or else this glutton be,
        To eat the world's due, by the grave and thee.""";

        Path path = Path.of("files/sonnet.txt");
        try (var outputStream = Files.newOutputStream(path);
            var writer = new OutputStreamWriter(outputStream);) {

            writer.write(message);

        } catch (IOException e) {
            e.printStackTrace();
        }

        long size;
        try {
            size = Files.size(path);
            IO.println("size = " + size);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }


        // Reading characters using an InputStreamReader
        String sonnet = null;
        try (var inputStream = Files.newInputStream(path);
            var reader = new InputStreamReader(inputStream);
            var bufferedReader = new BufferedReader(reader);
            Stream<String> lines = bufferedReader.lines();) {

            sonnet = lines.collect(Collectors.joining("\n"));

        } catch (IOException e) {
            e.printStackTrace();
        }

        IO.println("sonnet = \n" + sonnet);
        
    }
    
}
