package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CsvUtils {
    public static List<String[]> readCSV(String path) {
        List<String[]> records = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while((line = br.readLine()) != null) {
                String[] cols = line.split(",(?=([^\"]*\"[^\"]*\")*[^\"]*$)"); // naive split with commas
                records.add(cols);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return records;
    }
}
