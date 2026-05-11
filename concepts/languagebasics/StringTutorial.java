package concepts.languagebasics;

public class StringTutorial {
    public static void main(String[] args) {
        String arg1 = "4.5";
        String arg2 = "87.2";

        //Number subclass provide a class named valueOf() that converts string to an object of that type

        float a = Float.valueOf(arg1).floatValue();
        float b = Float.valueOf(arg2).floatValue();

        IO.println("a + b = " + (a+b));
        
        // Number class also support parseFloat() method which convert strings to primitive numbers

        float c = Float.parseFloat(arg2);
        IO.println(c);

        // Converting primitives to string. Each Number class supports toString method converting primitive value to String

        String s = Float.toString(c);
        IO.println(s);
        IO.println("**************************");

        final String FPATH = "/home/user/index.html";
        Filename myHomePage = new Filename(FPATH, '/', '.');
        IO.println("Extension = " +myHomePage.extension());
        IO.println("Filename = " + myHomePage.filename());
        IO.println("Path = " + myHomePage.path());
    }

    /**
     * boolean equals(Object anObject): Return true if and only if the argument is a String object 
     * that represents the same sequence of characters as this object
     */
}

class Filename {
    private String fullPath;
    private char pathSeparator, extensionSeparator;
    
    public Filename(String str, char sep, char ext) {
        fullPath = str;
        pathSeparator = sep;
        extensionSeparator = ext;
    }

    public String extension() {
        int ext = fullPath.lastIndexOf(extensionSeparator);
        if (ext == -1) {
            return "";
        } else {
            return fullPath.substring(ext+1);
        }
    }

    public String filename() {
        int dot = fullPath.lastIndexOf(extensionSeparator);
        int sep = fullPath.lastIndexOf(pathSeparator);
        if (dot == -1)
            return fullPath.substring(sep+1);
        else
            return fullPath.substring(sep+1, dot);
    }

    public String path() {
        int sep = fullPath.lastIndexOf(pathSeparator);
        return fullPath.substring(0, sep);
    }
}
