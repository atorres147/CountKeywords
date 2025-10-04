import java.io.*;
import java.util.*;

public class CountKeywords {
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.out.println("Usage: java CountKeywords <JavaSourceFile>");
            System.exit(1);
        }

        File file = new File(args[0]);
        if (!file.exists()) {
            System.out.println("The number of keywords in " + args[0] + " is " + countKeywords(file));
            System.exit(2);
        }

        System.out.println("The number of keywords in " + args[0] +
                " is " + countKeywords(file));
    }

    public static int countKeywords(File file) throws Exception {
        String[] keywordString = {
                "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const",
                "continue", "default", "do", "double", "else", "enum", "extends", "for", "final", "finally",
                "float", "goto", "if", "implements", "import", "instanceof", "int", "interface", "long",
                "native", "new", "package", "private", "protected", "public", "return", "short", "static",
                "strictfp", "super", "switch", "synchronized", "this", "throw", "throws", "transient", "try",
                "void", "volatile", "while", "true", "false", "null"
        };

        Set<String> keywordSet = new HashSet<>(Arrays.asList(keywordString));
        int count = 0;

        BufferedReader reader = new BufferedReader(new FileReader(file));
        boolean inBlockComment = false;

        String line;
        while ((line = reader.readLine()) != null) {
            line = line.trim();

            // Skip block comments
            if (inBlockComment) {
                if (line.contains("*/")) {
                    inBlockComment = false;
                    line = line.substring(line.indexOf("*/") + 2);
                } else {
                    continue;
                }
            }

            // Remove line comments
            if (line.contains("//")) {
                line = line.substring(0, line.indexOf("//"));
            }

            // Remove block comments starting on this line
            if (line.contains("/*")) {
                int start = line.indexOf("/*");
                int end = line.indexOf("*/", start + 2);
                if (end != -1) {
                    line = line.substring(0, start) + line.substring(end + 2);
                } else {
                    line = line.substring(0, start);
                    inBlockComment = true;
                }
            }

            // Remove string literals
            line = line.replaceAll("\"(\\\\.|[^\"\\\\])*\"", " ");

            // Tokenize and count keywords
            String[] tokens = line.split("\\W+");
            for (String token : tokens) {
                if (keywordSet.contains(token)) {
                    count++;
                }
            }
        }

        reader.close();
        return count;
    }
}

