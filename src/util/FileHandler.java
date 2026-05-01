//ريم سعيد عبدالعزيز السرساوي
//220220656

package util;

import model.Task;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class FileHandler {

    private static final String FILE_NAME = "tasks.csv";

    public static List<Task> loadTasks() {

        List<Task> list = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] p = line.split(",");

                list.add(new Task(
                        Integer.parseInt(p[0]),
                        p[1],
                        p[2],
                        p[3],
                        LocalDate.parse(p[4])
                ));
            }

        } catch (Exception e) {
            System.out.println("Load error");
        }

        return list;
    }

    public static void saveTasks(List<Task> tasks) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Task t : tasks) {
                bw.write(t.toCSV());
                bw.newLine();
            }

        } catch (Exception e) {
            System.out.println("Save error");
        }
    }
}