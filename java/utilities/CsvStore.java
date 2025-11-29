/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilities;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Aaron
 */
public class CsvStore {
    public static void append(String path, List<String[]> rows, boolean skipHeader) {
        boolean fileExists = new File(path).exists();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path, true))) {
            int startIndex = 0;
            if (fileExists && skipHeader) {
                startIndex = 1;
            }
            for (int i = startIndex; i < rows.size(); i++) {
                bw.write(String.join(",", rows.get(i)));
                bw.newLine();
            }
            bw.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static List<String[]> read(String path) {
        List<String[]> rows = new ArrayList<>();

        File file = new File(path);
        if (!file.exists()) {
            return rows;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                rows.add(line.split(","));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return rows;
    }
}
