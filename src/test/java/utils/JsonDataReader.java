package utils;

import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonDataReader {

    public static String readJson(String path) {

        try {

            return new String(
                    Files.readAllBytes(Paths.get(path))
            );
        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }
}
