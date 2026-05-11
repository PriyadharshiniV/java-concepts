package concepts.languagebasics;
/**
 * Always prefer reversed internet domain name for package name
 * Like for example.com use com.example.mypackagename
 */
import java.util.Arrays;

public class ArrayCopy {
    public static void main(String[] args) {
        int[] original = {1, 2, 3, 4, 5};
        int[] copy = new int[original.length];

        //Manual copy
        for (int i = 0; i < original.length; i++)
            copy[i] = original[i];

        IO.println("Original: " + Arrays.toString(original));
        IO.println("Copy: " + Arrays.toString(copy));

        copy[0] = 999;
        copy[4] = 777;

        IO.println("");
        IO.println("After modifying the copy:");
        IO.println("Original: " + Arrays.toString(original));
        IO.println("Copy: " + Arrays.toString(copy));

        int[] source = {10, 20, 30, 40, 50};
        int[] destination = new int[5];
        System.arraycopy(source, 0, destination, 0, source.length);

        IO.println("");
        IO.println("Using System.arraycopy:");
        IO.println("Source: " + Arrays.toString(source));
        IO.println("Destination: " + Arrays.toString(destination));

        String[] copyFrom = {
            "Affogato", "Americano", "Cappuccino", "Corretto", "Cortado",
            "Doppio", "Espresso", "Frappucino", "Freddo", "Lungo", "Macchiato",
            "Marocchino", "Ristretto" };

        String[] copyTo = Arrays.copyOfRange(copyFrom, 2, 9); // 2nd parameter inclusive 3rd parameter exclusive
        IO.println("");
        for (String coffee : copyTo) {
            IO.print(coffee + " ");
        }
        IO.println("");
        Arrays.stream(copyTo).map(coffee -> coffee + " ").forEach(IO::print);
        
        IO.println("");
        IO.println(Arrays.toString(copyTo));
        
        IO.println("");
        String check = """
                Hi my name is Priyadharshini
                I am preparing for my interviews
                """;
        IO.println(check);

        String fs = """
                The value of the float variable is %f,
                while the value of the integer variable is %d, 
                and the string is %s
                """;
        var floatVar = 3.14f;
        var intVar = 314;
        var stringVar = "314";
        IO.println(String.format(fs, floatVar, intVar, stringVar));
    }
}


