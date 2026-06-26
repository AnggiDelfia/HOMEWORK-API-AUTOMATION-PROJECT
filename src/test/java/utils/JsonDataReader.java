package utils;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class JsonDataReader {

    public static String readJson(String fileName) {

        try (InputStream inputStream = JsonDataReader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {

            if (inputStream == null) {
                throw new RuntimeException("File not found: " + fileName);
            }

            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}