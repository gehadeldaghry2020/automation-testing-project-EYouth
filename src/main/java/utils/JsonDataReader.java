package utils;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.FileReader;

public class JsonDataReader {

    private static JsonObject jsonData;

    static {
        try {
            FileReader reader = new FileReader(
                    "src/test/resources/registrationData.json"
            );
            jsonData = JsonParser.parseReader(reader).getAsJsonObject();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getData(String testCase, String key) {
        return jsonData
                .getAsJsonObject(testCase)
                .get(key)
                .getAsString();
    }
}
