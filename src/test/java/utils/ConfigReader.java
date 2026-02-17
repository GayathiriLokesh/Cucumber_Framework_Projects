package utils;
import java.io.*;
import java.util.*;

public class ConfigReader {
    public static String read(String key){
        return read(key,Constants.CONFIG_FILE_PATH);
    }
    public static String read(String key,String path){
        Properties properties=new Properties();
        try(FileInputStream fis=new FileInputStream(path)) {
            properties.load(fis);
        }
        catch (IOException ioException){ioException.printStackTrace();}
        return properties.getProperty(key);
    }
}
