package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop = new Properties();
    static {
        try(FileInputStream fis = new FileInputStream("config.properties")){
            prop.load(fis);
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties");
        }
    }

    public static String get(String key){
        return prop.getProperty(key);
    }
}
